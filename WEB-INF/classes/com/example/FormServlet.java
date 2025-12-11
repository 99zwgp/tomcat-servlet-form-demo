package com.example;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

// Servlet 3.0+注解：配置Servlet名称和访问路径（无需web.xml）
@WebServlet(name = "FormServlet", urlPatterns = "/FormServlet")
public class FormServlet extends HttpServlet {

    // 处理POST请求（与前端Ajax的method一致）
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 1. 解决中文乱码问题（请求和响应都需设置）
        // 注意：对于application/x-www-form-urlencoded编码，需要在获取参数前设置编码
        request.setCharacterEncoding("UTF-8"); // 处理表单提交的中文
        response.setContentType("text/html;charset=UTF-8"); // 响应给前端的中文

        // 2. 获取表单数据（根据前端控件的name属性）
        // 2.1 普通单值控件（文本框、密码框、文本域、单选按钮、下拉列表）
        String username = request.getParameter("username"); // 姓名
        String password = request.getParameter("password"); // 密码
        String intro = request.getParameter("intro");       // 个人简介
        String gender = request.getParameter("gender");     // 性别
        String education = request.getParameter("education"); // 学历

        // 2.2 多值控件（复选框）：用getParameterValues获取数组
        String[] hobbies = request.getParameterValues("hobbies"); // 兴趣爱好

        // 构建响应HTML
        StringBuilder htmlResponse = new StringBuilder();
        htmlResponse.append("<!DOCTYPE html>")
                   .append("<html>")
                   .append("<head>")
                   .append("<meta charset='UTF-8'>")
                   .append("<title>表单提交结果</title>")
                   .append("<style>")
                   .append("body { font-family: Arial, sans-serif; margin: 40px; }")
                   .append(".result { background: #f5f5f5; padding: 20px; border-radius: 5px; }")
                   .append("</style>")
                   .append("</head>")
                   .append("<body>")
                   .append("<h2>表单提交成功！</h2>")
                   .append("<div class='result'>")
                   .append("<h3>您的提交信息：</h3>");
        
        // 添加表单数据到响应
        htmlResponse.append("<p><strong>姓名：</strong>").append(username != null ? username : "未填写").append("</p>")
                   .append("<p><strong>密码：</strong>").append(password != null ? "***" : "未填写").append("</p>")
                   .append("<p><strong>个人简介：</strong>").append(intro != null ? intro : "未填写").append("</p>")
                   .append("<p><strong>性别：</strong>").append(gender != null ? (gender.equals("male") ? "男" : "女") : "未选择").append("</p>")
                   .append("<p><strong>学历：</strong>").append(getEducationCN(education)).append("</p>");
        
        // 处理兴趣爱好（多选框）
        if (hobbies != null && hobbies.length > 0) {
            StringBuilder hobbiesStr = new StringBuilder();
            for (String hobby : hobbies) {
                switch (hobby) {
                    case "reading": hobbiesStr.append("阅读"); break;
                    case "sports": hobbiesStr.append("运动"); break;
                    case "coding": hobbiesStr.append("编程"); break;
                    default: hobbiesStr.append(hobby);
                }
                hobbiesStr.append(", ");
            }
            if (hobbiesStr.length() > 0) {
                hobbiesStr.setLength(hobbiesStr.length() - 2); // 移除最后的逗号和空格
            }
            htmlResponse.append("<p><strong>兴趣爱好：</strong>").append(hobbiesStr.toString()).append("</p>");
        } else {
            htmlResponse.append("<p><strong>兴趣爱好：</strong>未选择</p>");
        }
        
        htmlResponse.append("</div>")
                   .append("<br><a href='form.html'>返回表单</a>")
                   .append("</body>")
                   .append("</html>");
        
        // 发送响应
        PrintWriter out = response.getWriter();
        out.println(htmlResponse.toString());
    }

    // 辅助方法：将学历英文值转为中文（如college→大专）
    private String getEducationCN(String education) {
        if (education == null) return "未知";
        switch (education) {
            case "highschool": return "高中";
            case "college": return "大专";
            case "bachelor": return "本科";
            case "master": return "硕士";
            default: return "未知";
        }
    }

    // 辅助方法：将兴趣爱好数组转为字符串（如["reading","coding"]→阅读, 编程）
    private String getHobbiesStr(String[] hobbies) {
        if (hobbies == null || hobbies.length == 0) {
            return "无";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < hobbies.length; i++) {
            switch (hobbies[i]) {
                case "reading": sb.append("阅读"); break;
                case "sports": sb.append("运动"); break;
                case "coding": sb.append("编程"); break;
                default: sb.append(hobbies[i]); // 如果值不在预期中，直接显示原值
            }
            if (i != hobbies.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}