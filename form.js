// 1. 获取表单和按钮元素
const form = document.getElementById("userForm");
const submitBtn = document.getElementById("submitBtn");
const resultDiv = document.getElementById("result");

// 2. 给提交按钮绑定点击事件
submitBtn.addEventListener("click", function () {
  // 3. 手动收集表单数据
  const formData = new URLSearchParams();
  
  // 收集文本字段
  formData.append("username", document.getElementById("username").value);
  formData.append("password", document.getElementById("password").value);
  formData.append("intro", document.getElementById("intro").value);
  
  // 收集单选按钮（性别）
  const genderRadio = document.querySelector('input[name="gender"]:checked');
  if (genderRadio) {
    formData.append("gender", genderRadio.value);
  }
  
  // 收集复选框（兴趣爱好）
  const hobbyCheckboxes = document.querySelectorAll('input[name="hobbies"]:checked');
  console.log("选中的兴趣爱好数量:", hobbyCheckboxes.length);
  hobbyCheckboxes.forEach((checkbox, index) => {
    console.log("兴趣爱好" + index + ":", checkbox.value);
    // 确保使用正确的参数名
    formData.append("hobbies", checkbox.value);
  });
  
  // 如果没有选中任何复选框，也添加一个空的hobbies参数
  if (hobbyCheckboxes.length === 0) {
    formData.append("hobbies", "");
  }
  
  // 收集下拉列表（学历）
  const educationSelect = document.getElementById("education");
  formData.append("education", educationSelect.value);
  
  // 调试：打印表单数据
  console.log("提交的数据:", formData.toString());

  // 4. 创建XMLHttpRequest对象（Ajax核心）
  const xhr = new XMLHttpRequest();

  // 5. 配置请求：POST方法，请求地址为Servlet的URL
  const url = "/Test3/FormServlet?t=" + new Date().getTime();
  xhr.open("POST", url, true);
  
  // 设置Content-Type
  xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

  // 6. 设置响应处理逻辑
  xhr.onreadystatechange = function () {
    if (xhr.readyState === 4) {
      if (xhr.status === 200) {
        resultDiv.innerHTML = `<h3>后端返回的您的信息：</h3>${xhr.responseText}`;
      } else {
        console.error('请求失败:', xhr.status, xhr.statusText);
        resultDiv.innerHTML = `<h3 style="color: red;">提交失败，请检查控制台错误信息</h3>`;
      }
    }
  };

  // 7. 发送请求
  xhr.send(formData.toString());
});
