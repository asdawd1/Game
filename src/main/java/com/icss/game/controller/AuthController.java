package com.icss.game.controller;

import com.icss.game.model.User;
import com.icss.game.model.UserGame;
import com.icss.game.service.UserGameService;
import com.icss.game.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserGameService userGameService;

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userService.login(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/gc/f2";
        } else {
            model.addAttribute("error", "用户名或密码错误");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        // 获取用户购买的游戏
        List<UserGame> userGames = userGameService.getUserGames(user.getId());
        model.addAttribute("user", user);
        model.addAttribute("userGames", userGames);
        return "profile";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user, Model model) {
        try {
            user.setRegisterDate(new Date());
            userService.register(user);
            model.addAttribute("success", "注册成功，请登录");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "注册失败: " + e.getMessage());
            return "register";
        }
    }

    // 新增：删除已购买游戏
    @PostMapping("/profile/deleteGame")
    public String deleteUserGame(@RequestParam("userGameId") Integer userGameId,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                redirectAttributes.addFlashAttribute("error", "请先登录");
                return "redirect:/login";
            }

            System.out.println("删除用户游戏记录 - 用户ID: " + user.getId() + ", 记录ID: " + userGameId);

            // 执行删除
            userGameService.deleteUserGame(userGameId, user.getId());

            redirectAttributes.addFlashAttribute("success", "游戏已从您的库中移除");

        } catch (Exception e) {
            System.err.println("删除用户游戏时发生错误: " + e.getMessage());
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "删除失败: " + e.getMessage());
        }

        return "redirect:/profile";
    }

    // 新增：修改密码
    @PostMapping("/profile/updatePassword")
    public String updatePassword(@RequestParam("oldPassword") String oldPassword,
                                 @RequestParam("newPassword") String newPassword,
                                 @RequestParam("confirmPassword") String confirmPassword,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                redirectAttributes.addFlashAttribute("error", "请先登录");
                return "redirect:/login";
            }

            System.out.println("修改密码 - 用户ID: " + user.getId());

            // 验证新密码确认
            if (!newPassword.equals(confirmPassword)) {
                redirectAttributes.addFlashAttribute("error", "新密码与确认密码不一致");
                return "redirect:/profile";
            }

            // 执行密码修改
            userService.updatePassword(user.getId(), oldPassword, newPassword);

            redirectAttributes.addFlashAttribute("success", "密码修改成功");

        } catch (Exception e) {
            System.err.println("修改密码时发生错误: " + e.getMessage());
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "修改密码失败: " + e.getMessage());
        }

        return "redirect:/profile";
    }

    // 新增：修改邮箱
    @PostMapping("/profile/updateEmail")
    public String updateEmail(@RequestParam("newEmail") String newEmail,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                redirectAttributes.addFlashAttribute("error", "请先登录");
                return "redirect:/login";
            }

            System.out.println("修改邮箱 - 用户ID: " + user.getId() + ", 新邮箱: " + newEmail);

            // 执行邮箱修改
            userService.updateEmail(user.getId(), newEmail);

            // 更新session中的用户信息
            User updatedUser = userService.getUserById(user.getId());
            session.setAttribute("user", updatedUser);

            redirectAttributes.addFlashAttribute("success", "邮箱修改成功");

        } catch (Exception e) {
            System.err.println("修改邮箱时发生错误: " + e.getMessage());
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "修改邮箱失败: " + e.getMessage());
        }

        return "redirect:/profile";
    }
    @GetMapping("/profile/api/data")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getProfileData(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                response.put("success", false);
                response.put("message", "用户未登录");
                return ResponseEntity.ok(response);
            }

            // 获取用户购买的游戏
            List<UserGame> userGames = userGameService.getUserGames(user.getId());

            response.put("success", true);
            response.put("user", user);
            response.put("userGames", userGames);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "获取用户数据失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}

