// js/profile.js
const { createApp, ref, computed, onMounted } = Vue;

createApp({
    setup() {
        // 响应式数据
        const currentUser = ref({});
        const user = ref({});
        const userGames = ref([]);
        const searchKeyword = ref('');

        // 模态框状态
        const showDeleteModal = ref(false);
        const showPasswordModal = ref(false);
        const showEmailModal = ref(false);

        // 表单数据
        const deletingGame = ref(null);
        const passwordForm = ref({
            oldPassword: '',
            newPassword: '',
            confirmPassword: ''
        });
        const emailForm = ref({
            newEmail: ''
        });

        // 加载状态
        const deleteLoading = ref(false);
        const passwordLoading = ref(false);
        const emailLoading = ref(false);

        // 消息状态
        const successMessage = ref('');
        const errorMessage = ref('');
        const toast = ref({
            show: false,
            message: '',
            type: 'success',
            icon: 'fas fa-check-circle'
        });

        // 密码验证状态
        const passwordStrengthText = ref('');
        const passwordMatchText = ref('');
        const passwordMatchClass = ref('text-gray-500');

        // 计算属性
        const canSubmitPassword = computed(() => {
            return passwordForm.value.newPassword.length >= 6 &&
                passwordForm.value.newPassword === passwordForm.value.confirmPassword;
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

        const loadUserData = async () => {
            try {
                // 从session获取当前用户
                const userResponse = await axios.get('/gc/api/user/games');
                if (userResponse.data.success) {
                    userGames.value = userResponse.data.userGames || [];
                }

                // 加载用户基本信息
                const profileResponse = await axios.get('/profile/api/data');
                if (profileResponse.data.success) {
                    user.value = profileResponse.data.user;
                    currentUser.value = profileResponse.data.user;
                }
            } catch (error) {
                console.error('加载用户数据失败:', error);
                showToast('加载用户数据失败', 'error');
            }
        };

        const searchGames = () => {
            if (searchKeyword.value) {
                window.location.href = `/gc/search?keyword=${encodeURIComponent(searchKeyword.value)}`;
            }
        };

        const getImageUrl = (imgPath) => {
            if (!imgPath) return '/img/default.jpg';
            if (imgPath.startsWith('http')) return imgPath;
            return imgPath.startsWith('/') ? imgPath : `/${imgPath}`;
        };

        const handleImageError = (event) => {
            event.target.src = '/img/default.jpg';
        };

        const formatDate = (dateString) => {
            if (!dateString) return '';
            const date = new Date(dateString);
            return date.toISOString().split('T')[0];
        };

        // 模态框控制方法
        const openDeleteModal = (userGame) => {
            deletingGame.value = userGame;
            showDeleteModal.value = true;
        };

        const closeDeleteModal = () => {
            showDeleteModal.value = false;
            deletingGame.value = null;
        };

        const openPasswordModal = () => {
            showPasswordModal.value = true;
            resetPasswordForm();
        };

        const closePasswordModal = () => {
            showPasswordModal.value = false;
            resetPasswordForm();
        };

        const openEmailModal = () => {
            showEmailModal.value = true;
            emailForm.value.newEmail = '';
        };

        const closeEmailModal = () => {
            showEmailModal.value = false;
            emailForm.value.newEmail = '';
        };

        // 密码强度检查
        const checkPasswordStrength = () => {
            const password = passwordForm.value.newPassword;
            let strength = 0;
            let tipsText = '';

            if (password.length >= 6) strength++;
            if (password.length >= 8) strength++;
            if (/[A-Z]/.test(password)) strength++;
            if (/[0-9]/.test(password)) strength++;
            if (/[^A-Za-z0-9]/.test(password)) strength++;

            const strengthBar = document.getElementById('passwordStrength');
            if (password.length === 0) {
                passwordStrengthText.value = '';
                strengthBar.style.width = '0%';
                strengthBar.className = 'password-strength w-full';
            } else if (strength <= 2) {
                passwordStrengthText.value = '密码强度：弱';
                strengthBar.style.width = '33%';
                strengthBar.className = 'password-strength w-full password-weak';
            } else if (strength <= 4) {
                passwordStrengthText.value = '密码强度：中';
                strengthBar.style.width = '66%';
                strengthBar.className = 'password-strength w-full password-medium';
            } else {
                passwordStrengthText.value = '密码强度：强';
                strengthBar.style.width = '100%';
                strengthBar.className = 'password-strength w-full password-strong';
            }

            checkPasswordMatch();
        };

        // 密码匹配检查
        const checkPasswordMatch = () => {
            const password = passwordForm.value.newPassword;
            const confirmPassword = passwordForm.value.confirmPassword;

            if (confirmPassword.length === 0) {
                passwordMatchText.value = '';
                passwordMatchClass.value = 'text-gray-500';
            } else if (password === confirmPassword) {
                passwordMatchText.value = '✓ 密码匹配';
                passwordMatchClass.value = 'text-green-600';
            } else {
                passwordMatchText.value = '✗ 密码不匹配';
                passwordMatchClass.value = 'text-red-600';
            }
        };

        // 重置密码表单
        const resetPasswordForm = () => {
            passwordForm.value = {
                oldPassword: '',
                newPassword: '',
                confirmPassword: ''
            };
            passwordStrengthText.value = '';
            passwordMatchText.value = '';
            passwordMatchClass.value = 'text-gray-500';

            const strengthBar = document.getElementById('passwordStrength');
            if (strengthBar) {
                strengthBar.style.width = '0%';
                strengthBar.className = 'password-strength w-full';
            }
        };

        // 表单提交方法
        const confirmDeleteGame = async () => {
            if (!deletingGame.value) return;

            deleteLoading.value = true;
            try {
                const formData = new FormData();
                formData.append('userGameId', deletingGame.value.id);

                const response = await axios.post('/profile/deleteGame', formData);

                if (response.status === 200) {
                    showToast('游戏已从您的库中移除', 'success');
                    closeDeleteModal();
                    await loadUserData(); // 重新加载数据
                }
            } catch (error) {
                console.error('删除游戏失败:', error);
                showToast('删除失败: ' + error.response?.data?.message || error.message, 'error');
            } finally {
                deleteLoading.value = false;
            }
        };

        const submitPasswordUpdate = async () => {
            if (!canSubmitPassword.value) return;

            passwordLoading.value = true;
            try {
                const formData = new FormData();
                formData.append('oldPassword', passwordForm.value.oldPassword);
                formData.append('newPassword', passwordForm.value.newPassword);
                formData.append('confirmPassword', passwordForm.value.confirmPassword);

                const response = await axios.post('/profile/updatePassword', formData);

                if (response.status === 200) {
                    showToast('密码修改成功', 'success');
                    closePasswordModal();
                    resetPasswordForm();
                }
            } catch (error) {
                console.error('修改密码失败:', error);
                showToast('修改密码失败: ' + error.response?.data?.message || error.message, 'error');
            } finally {
                passwordLoading.value = false;
            }
        };

        const submitEmailUpdate = async () => {
            if (!emailForm.value.newEmail) return;

            emailLoading.value = true;
            try {
                const formData = new FormData();
                formData.append('newEmail', emailForm.value.newEmail);

                const response = await axios.post('/profile/updateEmail', formData);

                if (response.status === 200) {
                    showToast('邮箱修改成功', 'success');
                    closeEmailModal();
                    await loadUserData(); // 重新加载数据以更新邮箱显示
                }
            } catch (error) {
                console.error('修改邮箱失败:', error);
                showToast('修改邮箱失败: ' + error.response?.data?.message || error.message, 'error');
            } finally {
                emailLoading.value = false;
            }
        };

        // 初始化URL参数中的消息
        const initMessagesFromUrl = () => {
            const urlParams = new URLSearchParams(window.location.search);
            const success = urlParams.get('success');
            const error = urlParams.get('error');

            if (success) {
                successMessage.value = success;
                setTimeout(() => successMessage.value = '', 5000);
            }
            if (error) {
                errorMessage.value = error;
                setTimeout(() => errorMessage.value = '', 5000);
            }
        };

        // 生命周期
        onMounted(() => {
            loadUserData();
            initMessagesFromUrl();
        });

        return {
            // 状态
            currentUser,
            user,
            userGames,
            searchKeyword,
            showDeleteModal,
            showPasswordModal,
            showEmailModal,
            deletingGame,
            passwordForm,
            emailForm,
            deleteLoading,
            passwordLoading,
            emailLoading,
            successMessage,
            errorMessage,
            toast,
            passwordStrengthText,
            passwordMatchText,
            passwordMatchClass,

            // 计算属性
            canSubmitPassword,

            // 方法
            loadUserData,
            searchGames,
            getImageUrl,
            handleImageError,
            formatDate,
            openDeleteModal,
            closeDeleteModal,
            openPasswordModal,
            closePasswordModal,
            openEmailModal,
            closeEmailModal,
            checkPasswordStrength,
            checkPasswordMatch,
            resetPasswordForm,
            confirmDeleteGame,
            submitPasswordUpdate,
            submitEmailUpdate,
            showToast
        };
    }
}).mount('#app');