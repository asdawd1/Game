// static/js/gameIndex.js
const { createApp, ref, computed, onMounted } = Vue;

const gameIndexApp = createApp({
    setup() {
        const games = ref([]);
        const currentUser = ref(null);
        const searchKeyword = ref('');
        const loading = ref(true);

        const toast = ref({
            show: false,
            message: '',
            type: 'success',
            icon: 'fas fa-check-circle'
        });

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

        const filteredGames = computed(() => {
            if (!searchKeyword.value) {
                return games.value;
            }
            const keyword = searchKeyword.value.toLowerCase();
            return games.value.filter(game =>
                game.name.toLowerCase().includes(keyword) ||
                game.content.toLowerCase().includes(keyword) ||
                game.author.toLowerCase().includes(keyword) ||
                game.type.toLowerCase().includes(keyword)
            );
        });

        const getImageUrl = (imgPath) => {
            if (!imgPath) return '/img/default.jpg';
            if (imgPath.startsWith('http')) return imgPath;
            return imgPath.startsWith('/') ? imgPath : `/${imgPath}`;
        };

        const handleImageError = (event) => {
            event.target.src = '/img/default.jpg';
        };

        const searchGames = () => {
            if (searchKeyword.value) {
                window.location.href = `/gc/search?keyword=${encodeURIComponent(searchKeyword.value)}`;
            }
        };

        const handlePurchaseSubmit = (event, gameId) => {
            if (!currentUser.value) {
                event.preventDefault();
                showToast('请先登录', 'error');
                setTimeout(() => {
                    window.location.href = '/login';
                }, 1500);
                return false;
            }
            showToast('正在处理购买...', 'success');
            return true;
        };

        const loadGames = async () => {
            try {
                const response = await axios.get('/gc/api/games');
                if (response.data.success) {
                    games.value = response.data.games.slice(0, 4); // 只显示前4个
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

        onMounted(() => {
            loadGames();
        });

        return {
            games,
            currentUser,
            searchKeyword,
            loading,
            toast,
            filteredGames,
            getImageUrl,
            handleImageError,
            searchGames,
            handlePurchaseSubmit,
            showToast
        };
    }
});