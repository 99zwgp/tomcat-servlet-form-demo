# Tomcat Servlet 表单实验项目

## 项目结构
```
Test3/
├── form.html              # 前端HTML表单页面
├── form.js                # Ajax提交逻辑
└── WEB-INF/
    ├── web.xml           # Web应用配置文件
    ├── lib/
    │   └── servlet-api.jar  # Servlet API依赖
    └── classes/
        └── com/
            └── example/
                ├── FormServlet.java     # Servlet源码
                └── FormServlet.class    # 编译后的字节码
```

## 实验要求完成情况

✅ **已实现的功能：**

1. **表单控件** - 包含所有要求的控件类型：
   - 文本字段 (text) - 姓名
   - 密码字段 (password) - 密码
   - 文本区域 (textarea) - 个人简介
   - 单选按钮 (radio) - 性别
   - 复选框 (checkbox) - 兴趣爱好
   - 选择列表 (select) - 学历
   - 普通按钮 (button) - 重置
   - 提交按钮 (submit) - Ajax提交

2. **Ajax提交** - 使用POST方式异步提交表单数据

3. **Servlet处理** - 后端Servlet接收并处理表单数据

4. **数据返回** - 将处理后的数据返回前端显示

## 运行步骤

### 1. 环境要求
- JDK 8或以上版本
- Apache Tomcat 9.0或以上版本

### 2. 编译Servlet
```bash
# 进入WEB-INF/classes目录
cd d:/99zwgcode/Test3/WEB-INF/classes

# 编译Servlet（确保servlet-api.jar在lib目录中）
javac -cp ../lib/servlet-api.jar com/example/FormServlet.java
```

### 3. 部署到Tomcat

#### 方法一：直接部署
1. 将整个`Test3`文件夹复制到Tomcat的`webapps`目录下
2. 启动Tomcat服务器
3. 访问：`http://localhost:8080/Test3/form.html`

#### 方法二：打包成WAR文件
```bash
# 在项目根目录执行
cd d:/99zwgcode/Test3
jar -cvf Test3.war *
```
然后将`Test3.war`复制到Tomcat的`webapps`目录，重启Tomcat。

### 4. 测试功能
1. 在浏览器中打开表单页面
2. 填写各种表单控件的数据
3. 点击"提交（Ajax）"按钮
4. 查看页面下方显示的后端返回结果

## 技术要点

### 前端Ajax实现
- 使用`FormData`对象自动收集表单数据
- 使用`XMLHttpRequest`发送异步POST请求
- 响应数据直接显示在页面中

### 后端Servlet实现
- 使用`@WebServlet`注解配置访问路径
- 正确处理中文字符编码
- 使用`request.getParameter()`获取单值控件
- 使用`request.getParameterValues()`获取多值控件（复选框）
- 设置响应内容类型和字符编码

### 中文乱码处理
```java
// 处理请求中文乱码
request.setCharacterEncoding("UTF-8");
// 处理响应中文乱码  
response.setContentType("text/html;charset=UTF-8");
```

## 验证结果
提交表单后，你应该能在页面下方看到类似这样的返回信息：
```
姓名：张三
密码：123456
个人简介：我是一名学生
性别：男
学历：本科
兴趣爱好：阅读, 编程
```

## 故障排除

1. **404错误** - 检查Servlet路径配置和Tomcat部署
2. **中文乱码** - 确保设置了正确的字符编码
3. **编译错误** - 检查servlet-api.jar路径是否正确
4. **Ajax无响应** - 检查浏览器控制台的JavaScript错误

## 扩展练习
1. 添加表单验证功能
2. 实现数据库存储
3. 添加文件上传功能
4. 使用JSON格式进行数据交互