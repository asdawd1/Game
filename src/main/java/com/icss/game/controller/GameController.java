package com.icss.game.controller;

import com.icss.game.model.Game;
import com.icss.game.model.User;
import com.icss.game.model.UserGame;
import com.icss.game.service.GameService;
import com.icss.game.service.UserGameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("gc")
public class GameController {

    @Autowired
    private GameService gs;

    @Autowired
    private UserGameService userGameService;

    // 全查询
    @RequestMapping("fAll")
    public String findAll(Map<Object,Object> map, HttpSession session){
        List<Game> list = gs.findAll();
        List<String> gameTypes = list.stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());

        // 获取当前用户信息
        User user = (User) session.getAttribute("user");

        map.put("gameList", list);
        map.put("gameTypes", gameTypes);
        map.put("currentUser", user);
        return "games";
    }

    // API接口 - 获取所有游戏数据（JSON格式）
    @GetMapping("/api/games")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getAllGames(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Game> games = gs.findAll();
            List<String> gameTypes = games.stream()
                    .map(Game::getType)
                    .distinct()
                    .collect(Collectors.toList());

            // 获取当前用户信息
            User user = (User) session.getAttribute("user");

            response.put("success", true);
            response.put("games", games);
            response.put("gameTypes", gameTypes);
            response.put("currentUser", user);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "获取游戏列表失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // API接口 - 获取用户已购买的游戏
    @GetMapping("/api/user/games")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getUserGames(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                response.put("success", false);
                response.put("message", "用户未登录");
                return ResponseEntity.ok(response);
            }

            List<UserGame> userGames = userGameService.getUserGames(user.getId());
            response.put("success", true);
            response.put("userGames", userGames);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "获取用户游戏失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // 根据id查询游戏信息 - 页面路由
    @RequestMapping("findById")
    public String findById(@RequestParam("id") int id, Map<Object,Object> map, HttpSession session){
        System.out.println("查询游戏详情，ID: " + id);
        Game g = gs.findById(id);

        // 检查用户是否已购买此游戏
        User user = (User) session.getAttribute("user");
        if (user != null) {
            boolean hasPurchased = userGameService.hasPurchasedGame(user.getId(), id);
            map.put("hasPurchased", hasPurchased);
        } else {
            map.put("hasPurchased", false);
        }

        map.put("game", g);
        return "gamepage";
    }

    // 首页显示前四个数据
    @RequestMapping("f2")
    public String findBy2(Map<Object,Object> mm, HttpSession session){
        List<Game> glist = gs.findIndex();
        User user = (User) session.getAttribute("user");

        mm.put("gameList", glist);
        mm.put("currentUser", user);
        return "gameIndex";
    }

    // 查询价格在0-99的游戏
    @RequestMapping("f99")
    public String find99(Map<Object,Object> jj, HttpSession session){
        List<Game> gp99 = gs.findPrice99();
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        jj.put("gameList", gp99);
        jj.put("gameTypes", gameTypes);
        jj.put("currentUser", user);
        return "games";
    }

    // 查询价格在100-199的游戏
    @RequestMapping("f199")
    public String find199(Map<Object,Object> jj, HttpSession session){
        List<Game> gp199 = gs.findPrice199();
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        jj.put("gameList", gp199);
        jj.put("gameTypes", gameTypes);
        jj.put("currentUser", user);
        return "games";
    }

    // 查询价格在200-299的游戏
    @RequestMapping("f299")
    public String find299(Map<Object,Object> jj, HttpSession session){
        List<Game> gp299 = gs.findPrice299();
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        jj.put("gameList", gp299);
        jj.put("gameTypes", gameTypes);
        jj.put("currentUser", user);
        return "games";
    }

    // 查询价格在300-399的游戏
    @RequestMapping("f399")
    public String find399(Map<Object,Object> jj, HttpSession session){
        List<Game> gp399 = gs.findPrice399();
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        jj.put("gameList", gp399);
        jj.put("gameTypes", gameTypes);
        jj.put("currentUser", user);
        return "games";
    }

    // 查询评分在0-3的游戏
    @RequestMapping("f3")
    public String findRating3(Map<Object,Object> jj, HttpSession session){
        List<Game> gr3 = gs.findRating3();
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        jj.put("gameList", gr3);
        jj.put("gameTypes", gameTypes);
        jj.put("currentUser", user);
        return "games";
    }

    // 查询评分在3-4的游戏
    @RequestMapping("f4")
    public String findRating4(Map<Object,Object> jj, HttpSession session){
        List<Game> gr4 = gs.findRating4();
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        jj.put("gameList", gr4);
        jj.put("gameTypes", gameTypes);
        jj.put("currentUser", user);
        return "games";
    }

    // 查询评分在4-5的游戏
    @RequestMapping("f5")
    public String findRating5(Map<Object,Object> jj, HttpSession session){
        List<Game> gr5 = gs.findRating5();
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        jj.put("gameList", gr5);
        jj.put("gameTypes", gameTypes);
        jj.put("currentUser", user);
        return "games";
    }

    // 按类型查询
    @RequestMapping("findByType")
    public String findByType(@RequestParam("type") String type, Map<Object,Object> map, HttpSession session){
        List<Game> list = gs.findByType(type);
        // 保持类型列表
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        map.put("gameList", list);
        map.put("gameTypes", gameTypes);
        map.put("currentUser", user);
        return "games";
    }

    // 搜索接口
    @RequestMapping("search")
    public String searchByName(@RequestParam("keyword") String keyword, Map<Object,Object> map, HttpSession session) {
        List<Game> list = gs.searchByName(keyword);
        List<String> gameTypes = gs.findAll().stream()
                .map(Game::getType)
                .distinct()
                .collect(Collectors.toList());
        User user = (User) session.getAttribute("user");

        map.put("gameList", list);
        map.put("gameTypes", gameTypes);
        map.put("currentUser", user);
        return "games";
    }

    @PostMapping("add")
    public String addGame(
            @RequestParam("name") String name,
            @RequestParam("author") String author,
            @RequestParam("type") String type,
            @RequestParam("content") String content,
            @RequestParam("image") MultipartFile image,
            @RequestParam(value = "background", required = false) MultipartFile background,
            @RequestParam("rating") double rating,
            @RequestParam("price") double price,
            RedirectAttributes redirectAttributes) throws IOException {

        String imagePath = "/img/default.jpg";
        if (!image.isEmpty()) {
            String uploadDir = System.getProperty("user.dir") + "/src/main/resources/static/img/";
            File uploadPath = new File(uploadDir);
            if (!uploadPath.exists()) {
                uploadPath.mkdirs();
            }
            String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
            image.transferTo(new File(uploadDir + fileName));
            imagePath = "/img/" + fileName;
        }

        String backgroundPath = "/img/backgrounds/default-bg.jpg";
        if (background != null && !background.isEmpty()) {
            // 修改背景图片保存路径
            String uploadDir = System.getProperty("user.dir") + "/src/main/resources/static/img/backgrounds/";
            File uploadPath = new File(uploadDir);
            if (!uploadPath.exists()) {
                uploadPath.mkdirs();
            }
            String fileName = "bg_" + System.currentTimeMillis() + "_" + background.getOriginalFilename();
            background.transferTo(new File(uploadDir + fileName));
            backgroundPath = "/img/backgrounds/" + fileName;
        }

        Game game = new Game();
        game.setName(name);
        game.setAuthor(author);
        game.setType(type);
        game.setContent(content);
        game.setImg(imagePath);
        game.setBackground(backgroundPath);
        game.setRating(rating);
        game.setPrice(price);

        gs.saveGame(game);

        redirectAttributes.addFlashAttribute("message", "游戏添加成功！");
        return "redirect:/gc/fAll";
    }

    // API接口 - 添加游戏（JSON格式）
    @PostMapping("/api/games")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addGameApi(
            @RequestBody Game game,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        try {
            // 检查管理员权限
            User user = (User) session.getAttribute("user");
            if (user == null || !"admin".equals(user.getRole())) {
                response.put("success", false);
                response.put("message", "需要管理员权限");
                return ResponseEntity.ok(response);
            }

            // 设置默认图片
            if (game.getImg() == null || game.getImg().isEmpty()) {
                game.setImg("/img/default.jpg");
            }
            if (game.getBackground() == null || game.getBackground().isEmpty()) {
                game.setBackground("/img/default-bg.jpg");
            }

            gs.saveGame(game);

            response.put("success", true);
            response.put("message", "游戏添加成功");
            response.put("game", game);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "添加游戏失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // 删除游戏
    @PostMapping("delete")
    public String deleteGame(@RequestParam("id") int id,
                             RedirectAttributes redirectAttributes,
                             HttpSession session) {
        // 检查管理员权限
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            redirectAttributes.addFlashAttribute("error", "需要管理员权限");
            return "redirect:/gc/fAll";
        }

        gs.deleteGame(id);
        redirectAttributes.addFlashAttribute("message", "游戏删除成功！");
        return "redirect:/gc/fAll";
    }

    // 更新游戏
    @PostMapping("update")
    public String updateGame(
            @RequestParam("id") int id,
            @RequestParam("name") String name,
            @RequestParam("author") String author,
            @RequestParam("type") String type,
            @RequestParam("content") String content,
            @RequestParam("rating") double rating,
            @RequestParam("price") double price,
            RedirectAttributes redirectAttributes,
            HttpSession session) {

        // 检查管理员权限
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            redirectAttributes.addFlashAttribute("error", "需要管理员权限");
            return "redirect:/gc/fAll";
        }

        Game game = new Game();
        game.setId(id);
        game.setName(name);
        game.setAuthor(author);
        game.setType(type);
        game.setContent(content);
        game.setRating(rating);
        game.setPrice(price);

        gs.updateGame(game);

        redirectAttributes.addFlashAttribute("message", "游戏修改成功！");
        return "redirect:/gc/fAll";
    }

    // API接口 - 更新游戏（JSON格式）
    @PutMapping("/api/games/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateGameApi(
            @PathVariable("id") int id,
            @RequestBody Game game,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        try {
            // 检查管理员权限
            User user = (User) session.getAttribute("user");
            if (user == null || !"admin".equals(user.getRole())) {
                response.put("success", false);
                response.put("message", "需要管理员权限");
                return ResponseEntity.ok(response);
            }

            game.setId(id);
            gs.updateGame(game);

            response.put("success", true);
            response.put("message", "游戏更新成功");
            response.put("game", game);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "更新游戏失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // 购买游戏
    @PostMapping("purchase")
    public String purchaseGame(@RequestParam("gameId") int gameId,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        try {
            System.out.println("=== 开始购买流程 ===");
            System.out.println("游戏ID: " + gameId);

            User user = (User) session.getAttribute("user");
            if (user == null) {
                System.out.println("用户未登录");
                redirectAttributes.addFlashAttribute("error", "请先登录");
                return "redirect:/login";
            }

            System.out.println("用户ID: " + user.getId() + " 正在购买游戏ID: " + gameId);

            // 检查游戏是否存在
            Game game = gs.findById(gameId);
            if (game == null) {
                System.out.println("游戏不存在，ID: " + gameId);
                redirectAttributes.addFlashAttribute("error", "游戏不存在");
                return "redirect:/gc/fAll";
            }

            System.out.println("游戏存在: " + game.getName());

            // 检查是否已经购买过
            boolean alreadyPurchased = userGameService.hasPurchasedGame(user.getId(), gameId);
            if (alreadyPurchased) {
                System.out.println("用户已购买过此游戏");
                redirectAttributes.addFlashAttribute("error", "您已经购买过此游戏");
                return "redirect:/gc/fAll";
            }

            System.out.println("用户未购买过，开始执行购买...");

            // 执行购买
            userGameService.purchaseGame(user.getId(), gameId);

            System.out.println("购买成功 - 用户ID: " + user.getId() + ", 游戏ID: " + gameId);
            redirectAttributes.addFlashAttribute("success", "购买成功！");

        } catch (Exception e) {
            System.err.println("购买游戏时发生错误: " + e.getMessage());
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "购买失败: " + e.getMessage());
        }

        return "redirect:/gc/fAll";
    }

    // API接口 - 购买游戏（JSON格式）
    @PostMapping("/api/purchase")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> purchaseGameApi(
            @RequestParam("gameId") int gameId,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                response.put("success", false);
                response.put("message", "请先登录");
                return ResponseEntity.ok(response);
            }

            // 检查游戏是否存在
            Game game = gs.findById(gameId);
            if (game == null) {
                response.put("success", false);
                response.put("message", "游戏不存在");
                return ResponseEntity.ok(response);
            }

            // 检查是否已经购买过
            boolean alreadyPurchased = userGameService.hasPurchasedGame(user.getId(), gameId);
            if (alreadyPurchased) {
                response.put("success", false);
                response.put("message", "您已经购买过此游戏");
                return ResponseEntity.ok(response);
            }

            // 执行购买
            userGameService.purchaseGame(user.getId(), gameId);

            response.put("success", true);
            response.put("message", "购买成功！");
            response.put("game", game);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "购买失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // 检查用户是否已购买游戏
    @GetMapping("/api/check-purchase")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> checkPurchase(
            @RequestParam("gameId") int gameId,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                response.put("success", true);
                response.put("hasPurchased", false);
                response.put("message", "用户未登录");
                return ResponseEntity.ok(response);
            }

            boolean hasPurchased = userGameService.hasPurchasedGame(user.getId(), gameId);
            response.put("success", true);
            response.put("hasPurchased", hasPurchased);
            response.put("userId", user.getId());
            response.put("gameId", gameId);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "检查购买状态失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // 获取游戏详情
    @GetMapping("/api/games/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getGameById(
            @PathVariable("id") int id,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        try {
            Game game = gs.findById(id);
            if (game == null) {
                response.put("success", false);
                response.put("message", "游戏不存在");
                return ResponseEntity.ok(response);
            }

            // 检查用户购买状态
            User user = (User) session.getAttribute("user");
            boolean hasPurchased = false;
            if (user != null) {
                hasPurchased = userGameService.hasPurchasedGame(user.getId(), id);
            }

            response.put("success", true);
            response.put("game", game);
            response.put("hasPurchased", hasPurchased);
            response.put("currentUser", user);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "获取游戏详情失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}