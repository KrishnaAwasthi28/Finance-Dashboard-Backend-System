<h1 align="center">Finance Dashboard Backend System</h1>
<h3 align="center">Zorvyn Backend Intern Assignment</h3>

<p align="center">
  <b>Production-Ready Backend with Secure Authentication, Role-Based Access & Financial Analytics</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange">
  <img src="https://img.shields.io/badge/Spring%20Boot-Backend-green">
  <img src="https://img.shields.io/badge/Security-JWT-blue">
  <img src="https://img.shields.io/badge/Database-MySQL-blue">
  <img src="https://img.shields.io/badge/Deployment-AWS-yellow">
  <img src="https://img.shields.io/badge/API-Swagger-brightgreen">
</p>

<hr>

<h2>Live Demo</h2>

<p>
<b>Base URL:</b><br>
<a href="http://finance-dashboard-zorvyn.ap-south-1.elasticbeanstalk.com/">
http://finance-dashboard-zorvyn.ap-south-1.elasticbeanstalk.com/
</a>
</p>

<p>
<b>Swagger UI:</b><br>
<a href="http://finance-dashboard-zorvyn.ap-south-1.elasticbeanstalk.com/swagger-ui/index.html">
Explore APIs
</a>
</p>

<hr>

<h2>Abstract</h2>
<p>
This project is a production-grade backend system designed to manage financial records and provide real-time analytics through a secure and scalable architecture. It demonstrates backend engineering concepts such as authentication, role-based access control, data processing, and aggregation logic.
</p>

<hr>

<h2>Introduction</h2>
<p>
Financial systems require secure access, structured data management, and insightful analytics. This backend simulates a real-world finance dashboard where users interact with financial data based on permissions.
</p>

<ul>
<li>Role-based system</li>
<li>Transaction management</li>
<li>Dashboard analytics</li>
<li>Secure API access</li>
</ul>

<hr>

<h2>System Architecture</h2>

<pre>
Client → Controller → Service → Repository → Database
                ↓
           Security Layer (JWT)
</pre>

<ul>
<li>Controller: Handles API requests</li>
<li>Service: Business logic</li>
<li>Repository: Database interaction</li>
<li>Security: Authentication & Authorization</li>
</ul>

<hr>

<h2>API Flow</h2>

<pre>
User → Login → JWT Token
      ↓
Request + Token → Security Filter → Controller → Response
</pre>

<hr>

<h2>Tech Stack</h2>

<ul>
<li><b>Backend:</b> Spring Boot</li>
<li><b>Language:</b> Java</li>
<li><b>Database:</b> MySQL (AWS RDS)</li>
<li><b>Security:</b> Spring Security + JWT</li>
<li><b>Docs:</b> Swagger (OpenAPI)</li>
<li><b>Deployment:</b> AWS Elastic Beanstalk</li>
</ul>

<hr>

<h2>Authentication & Authorization</h2>

<h3>Authentication</h3>
<ul>
<li>JWT-based login system</li>
<li>Token required for all protected endpoints</li>
</ul>

<h3>Roles</h3>

<table border="1">
<tr><th>Role</th><th>Access</th></tr>
<tr><td>VIEWER</td><td>Dashboard only</td></tr>
<tr><td>ANALYST</td><td>Read + Create transactions</td></tr>
<tr><td>ADMIN</td><td>Full access</td></tr>
</table>

<hr>

<h2>User APIs</h2>

<pre>
GET    /users
PATCH  /users/{id}/role
PATCH  /users/{id}/status
</pre>

<hr>

<h2>Transaction APIs</h2>

<pre>
POST   /transactions
GET    /transactions?page=0&size=5&type=INCOME
GET    /transactions/{id}
PUT    /transactions/{id}
DELETE /transactions/{id}
</pre>

<h3>Features:</h3>
<ul>
<li>Pagination</li>
<li>Dynamic filtering</li>
<li>Soft delete</li>
</ul>

<hr>

<h2>Dashboard APIs</h2>

<pre>
GET /dashboard/summary
GET /dashboard/category-wise
GET /dashboard/recent
GET /dashboard/trends
</pre>

<ul>
<li>Total income & expense</li>
<li>Net balance</li>
<li>Category analytics</li>
<li>Monthly trends</li>
</ul>

<hr>

<h2>Features</h2>

<h3>Core</h3>
<ul>
<li>JWT authentication</li>
<li>Role-based access control</li>
<li>CRUD operations</li>
<li>Dashboard analytics</li>
</ul>

<h3>Advanced</h3>
<ul>
<li>Pagination</li>
<li>Filtering</li>
<li>Soft delete</li>
<li>Exception handling</li>
<li>Swagger documentation</li>
<li>AWS deployment</li>
</ul>

<hr>

<h2>Example Flow</h2>

<ol>
<li>User registers</li>
<li>User logs in → receives JWT</li>
<li>Admin assigns role</li>
<li>User creates transactions</li>
<li>Dashboard shows analytics</li>
</ol>

<hr>

<h2>Error Handling</h2>

<pre>
{
  "timestamp": "...",
  "status": 400,
  "message": "Invalid input"
}
</pre>

<hr>

<h2>Extra Efforts</h2>

<ul>
<li>JWT security implementation</li>
<li>Role-based authorization</li>
<li>Dynamic query filtering</li>
<li>Soft delete system</li>
<li>AWS deployment (RDS + Beanstalk)</li>
<li>Swagger integration</li>
<li>Clean architecture</li>
</ul>

<hr>

<h2>Assumptions</h2>

<ul>
<li>Default role = VIEWER</li>
<li>Admin manages roles</li>
<li>Single-role system</li>
</ul>

<hr>

<h2>Conclusion</h2>

<p>
This project demonstrates a production-ready backend system with secure authentication, scalable API design, and real-world data handling. It reflects strong backend engineering practices and system design skills.
</p>

<hr>

<h2>Highlight</h2>

<p align="center">
<b>Fully deployed, secure, scalable backend system with real-world architecture.</b>
</p>

<h2>Author</h2>

<p>
<b>Krishna Awasthi</b><br>
Backend Developer | Java & Spring Boot Enthusiast
</p>

<ul>
<li>Email: krishhawasthi28@gmail.com</li>
<li>LinkedIn: <a href="https://www.linkedin.com/in/krishna-awasthi-5a26a1213">linkedin.com/in/krishna-awasthi-5a26a1213</a></li>
<li>GitHub: <a href="https://github.com/KrishnaAwasthi28">github.com/KrishnaAwasthi28</a></li>
</ul>

<p>
Passionate about building scalable backend systems and solving real-world problems using clean architecture and modern technologies.
</p>