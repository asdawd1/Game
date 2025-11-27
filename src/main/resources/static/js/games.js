// static/js/games.js
const { createApp, ref, computed, onMounted } = Vue;

const gamesApp = createApp({
    setup() {
        // 响应式数据
        const currentUser = ref(null);
        const games = ref([]);
        const userGames = ref([]);
        const gameTypes = ref([]);
        const searchKeyword = ref('');
        const currentFilter = ref('all');
        const currentPriceFilter = ref('all');
        const currentRatingFilter = ref('all');
        const loading = ref(true);
        const addGameLoading = ref(false);
        const editGameLoading = ref(false);
        const deleteGameLoading = ref(false);

        // 模态框状态
        const showAddModal = ref(false);
        const showEditModal = ref(false);
        const showDeleteModal = ref(false);

        // 表单数据
        const newGame = ref({
            name: '',
            author: '',
            type: '',
            content: '',
            rating: 0,
            price: 0,
            image: null,
            background: null
        });

        const editingGame = ref({});
        const deletingGame = ref(null);

        // 消息提示
        const toast = ref({
            show: false,
            message: '',
            type: 'success',
            icon: 'fas fa-check-circle'
        });

        // 价格区间配置
        const priceRanges = ref([
            { label: '全部', value: 'all' },
            { label: '0-99元', value: '0-99' },
            { label: '100-199元', value: '100-199' },
            { label: '200-299元', value: '200-299' },
            { label: '300-399元', value: '300-399' }
        ]);

        // 评分区间配置
        const ratingRanges = ref([
            { label: '全部', value: 'all' },
            { label: '0 - 3.0', value: '0-3' },
            { label: '3.0 - 4.0', value: '3-4' },
            { label: '4.0 - 5.0', value: '4-5' }
        ]);

        // 计算属性
        const filteredGames = computed(() => {
            let filtered = [...games.value];

            // 搜索过滤
            if (searchKeyword.value) {
                const keyword = searchKeyword.value.toLowerCase();
                filtered = filtered.filter(game =>
                    game.name.toLowerCase().includes(keyword) ||
                    game.content.toLowerCase().includes(keyword) ||
                    game.author.toLowerCase().includes(keyword) ||
                    game.type.toLowerCase().includes(keyword)
                );
            }

            // 类型过滤
            if (currentFilter.value !== 'all') {
                filtered = filtered.filter(game => game.type === currentFilter.value);
            }

            // 价格过滤
            if (currentPriceFilter.value !== 'all') {
                const [min, max] = currentPriceFilter.value.split('-').map(Number);
                filtered = filtered.filter(game => game.price >= min && game.price <= max);
            }

            // 评分过滤
            if (currentRatingFilter.value !== 'all') {
                const [min, max] = currentRatingFilter.value.split('-').map(Number);
                filtered = filtered.filter(game => game.rating >= min && game.rating <= max);
            }

            return filtered;
        });

        // 是否有激活的筛选条件
        const hasActiveFilters = computed(() => {
            return currentFilter.value !== 'all' ||
                currentPriceFilter.value !== 'all' ||
                currentRatingFilter.value !== 'all' ||
                searchKeyword.value !== '';
        });

        // 方法
        const showToast = (message, type = 'success') => {
            const icons = {
                success: 'fas fa-check-circle',
                error: 'fas fa-exclamation-circle',
                warning: 'fas fa-exclamation-triangle'
            };

            toast.value = {
                show: true,
                message,
                type,
                icon: icons[type]
            };

            setTimeout(() => {
                toast.value.show = false;
            }, 3000);
        };

        const loadGames = async () => {
            loading.value = true;
            try {
                const response = await axios.get('/gc/api/games');
                if (response.data.success) {
                    games.value = response.data.games;
                    gameTypes.value = response.data.gameTypes;
                    currentUser.value = response.data.currentUser;
                } else {
                    showToast('加载游戏数据失败', 'error');
                }
            } catch (error) {
                console.error('加载游戏失败:', error);
                showToast('加载游戏数据失败', 'error');
            } finally {
                loading.value = false;
            }
        };

        const loadUserGames = async () => {
            if (!currentUser.value) return;

            try {
                const response = await axios.get('/gc/api/user/games');
                if (response.data.success) {
                    userGames.value = response.data.userGames;
                }
            } catch (error) {
                console.error('加载用户游戏失败:', error);
            }
        };

        const searchGames = () => {
            if (searchKeyword.value) {
                window.location.href = `/gc/search?keyword=${encodeURIComponent(searchKeyword.value)}`;
            }
        };

        const clearSearch = () => {
            searchKeyword.value = '';
        };

        const filterByType = (type) => {
            currentFilter.value = type;
        };

        const filterByPrice = (priceRange) => {
            currentPriceFilter.value = priceRange;
        };

        const filterByRating = (ratingRange) => {
            currentRatingFilter.value = ratingRange;
        };

        const clearFilters = () => {
            currentFilter.value = 'all';
            currentPriceFilter.value = 'all';
            currentRatingFilter.value = 'all';
            searchKeyword.value = '';
        };

        const getPriceRangeLabel = (value) => {
            const range = priceRanges.value.find(r => r.value === value);
            return range ? range.label : '';
        };

        const getRatingRangeLabel = (value) => {
            const range = ratingRanges.value.find(r => r.value === value);
            return range ? range.label : '';
        };

        const hasPurchased = (gameId) => {
            return userGames.value.some(userGame => userGame.gameId === gameId);
        };

        const getImageUrl = (imgPath) => {
            if (!imgPath) return '/img/default.jpg';
            if (imgPath.startsWith('http')) return imgPath;
            return imgPath.startsWith('/') ? imgPath : `/${imgPath}`;
        };

        const handleImageError = (event) => {
            event.target.src = '/img/default.jpg';
        };

        // 购买处理
        const handlePurchaseSubmit = (event, gameId) => {
            if (!currentUser.value) {
                event.preventDefault();
                showToast('请先登录', 'error');
                setTimeout(() => {
                    window.location.href = '/login';
                }, 1500);
                return false;
            }

            if (hasPurchased(gameId)) {
                event.preventDefault();
                showToast('您已经购买过此游戏', 'warning');
                return false;
            }

            showToast('正在处理购买...', 'success');
            return true;
        };

        // 文件上传处理
        const handleImageUpload = (event) => {
            newGame.value.image = event.target.files[0];
        };

        const handleBackgroundUpload = (event) => {
            newGame.value.background = event.target.files[0];
        };

        // 模态框控制方法
        const openAddGameModal = () => {
            if (!currentUser.value || currentUser.value.role !== 'admin') {
                showToast('需要管理员权限', 'error');
                return;
            }
            showAddModal.value = true;
        };

        const closeAddGameModal = () => {
            showAddModal.value = false;
            resetNewGameForm();
        };

        const openEditGameModal = (game, event) => {
            if (event) {
                event.preventDefault();
                event.stopPropagation();
            }
            if (!currentUser.value || currentUser.value.role !== 'admin') {
                showToast('需要管理员权限', 'error');
                return;
            }
            editingGame.value = { ...game };
            showEditModal.value = true;
        };

        const closeEditGameModal = () => {
            showEditModal.value = false;
            editingGame.value = {};
        };

        const openDeleteGameModal = (game, event) => {
            if (event) {
                event.preventDefault();
                event.stopPropagation();
            }
            if (!currentUser.value || currentUser.value.role !== 'admin') {
                showToast('需要管理员权限', 'error');
                return;
            }
            deletingGame.value = game;
            showDeleteModal.value = true;
        };

        const closeDeleteGameModal = () => {
            showDeleteModal.value = false;
            deletingGame.value = null;
        };

        // 添加游戏
        const submitAddGame = async () => {
            if (!currentUser.value || currentUser.value.role !== 'admin') {
                showToast('需要管理员权限', 'error');
                return;
            }

            addGameLoading.value = true;
            try {
                const formData = new FormData();
                formData.append('name', newGame.value.name);
                formData.append('author', newGame.value.author);
                formData.append('type', newGame.value.type);
                formData.append('content', newGame.value.content);
                formData.append('rating', newGame.value.rating);
                formData.append('price', newGame.value.price);

                if (newGame.value.image) {
                    formData.append('image', newGame.value.image);
                }
                if (newGame.value.background) {
                    formData.append('background', newGame.value.background);
                }

                const response = await axios.post('/gc/add', formData, {
                    headers: {
                        'Content-Type': 'multipart/form-data'
                    }
                });

                if (response.status === 200) {
                    showToast('游戏添加成功', 'success');
                    closeAddGameModal();
                    await loadGames();
                }
            } catch (error) {
                console.error('添加游戏失败:', error);
                showToast('添加游戏失败', 'error');
            } finally {
                addGameLoading.value = false;
            }
        };

        // 编辑游戏
        const submitEditGame = async () => {
            if (!currentUser.value || currentUser.value.role !== 'admin') {
                showToast('需要管理员权限', 'error');
                return;
            }

            editGameLoading.value = true;
            try {
                const formData = new FormData();
                formData.append('id', editingGame.value.id);
                formData.append('name', editingGame.value.name);
                formData.append('author', editingGame.value.author);
                formData.append('type', editingGame.value.type);
                formData.append('content', editingGame.value.content);
                formData.append('rating', editingGame.value.rating);
                formData.append('price', editingGame.value.price);

                const response = await axios.post('/gc/update', formData, {
                    headers: {
                        'Content-Type': 'multipart/form-data'
                    }
                });

                if (response.status === 200) {
                    showToast('游戏更新成功', 'success');
                    closeEditGameModal();
                    await loadGames();
                }
            } catch (error) {
                console.error('更新游戏失败:', error);
                showToast('更新游戏失败', 'error');
            } finally {
                editGameLoading.value = false;
            }
        };

        // 删除游戏
        const confirmDeleteGame = async () => {
            if (!currentUser.value || currentUser.value.role !== 'admin') {
                showToast('需要管理员权限', 'error');
                return;
            }

            deleteGameLoading.value = true;
            try {
                const formData = new FormData();
                formData.append('id', deletingGame.value.id);

                const response = await axios.post('/gc/delete', formData);

                if (response.status === 200) {
                    showToast('游戏删除成功', 'success');
                    closeDeleteGameModal();
                    await loadGames();
                }
            } catch (error) {
                console.error('删除游戏失败:', error);
                showToast('删除游戏失败', 'error');
            } finally {
                deleteGameLoading.value = false;
            }
        };

        const resetNewGameForm = () => {
            newGame.value = {
                name: '',
                author: '',
                type: '',
                content: '',
                rating: 0,
                price: 0,
                image: null,
                background: null
            };
        };

        const refreshGames = async () => {
            await loadGames();
            await loadUserGames();
            showToast('数据已刷新', 'success');
        };

        // 生命周期
        onMounted(() => {
            loadGames();
            loadUserGames();
        });

        return {
            // 状态
            currentUser,
            games,
            userGames,
            gameTypes,
            searchKeyword,
            currentFilter,
            currentPriceFilter,
            currentRatingFilter,
            loading,
            addGameLoading,
            editGameLoading,
            deleteGameLoading,
            showAddModal,
            showEditModal,
            showDeleteModal,
            newGame,
            editingGame,
            deletingGame,
            toast,
            priceRanges,
            ratingRanges,

            // 计算属性
            filteredGames,
            hasActiveFilters,

            // 方法
            loadGames,
            searchGames,
            clearSearch,
            filterByType,
            filterByPrice,
            filterByRating,
            clearFilters,
            getPriceRangeLabel,
            getRatingRangeLabel,
            hasPurchased,
            getImageUrl,
            handleImageError,
            handlePurchaseSubmit,
            handleImageUpload,
            handleBackgroundUpload,
            openAddGameModal,
            closeAddGameModal,
            openEditGameModal,
            closeEditGameModal,
            openDeleteGameModal,
            closeDeleteGameModal,
            submitAddGame,
            submitEditGame,
            confirmDeleteGame,
            refreshGames,
            showToast
        };
    }
});