<%@page import="emp.EmpBean"%>
<%@page import="emp.EmpDBBean"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
request.setCharacterEncoding("UTF-8");
%>
<%
	EmpDBBean db = EmpDBBean.getInstance();
	ArrayList<EmpBean> empList = db.showTable();
	String empno, ename, job, mgr, hiredate, sal, comm, deptno;
%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table border="1">
		<tr>
			<td>사원번호</td>
			<td>사원명</td>
			<td>직급</td>
			<td>상관번호</td>
			<td>입사일자</td>
			<td>급여</td>
			<td>커미션</td>
			<td>부서번호</td>
		</tr>

		<%
			for(int i=0; i<empList.size(); i++){
				EmpBean emp = empList.get(i);
				
				empno = emp.getEmpno();
				ename = emp.getEname();
				job = emp.getJob();
				mgr = emp.getMgr();
				hiredate = emp.getHiredate();
				sal = emp.getSal();
				comm = emp.getComm();
				deptno = emp.getDeptno();
				
				%>
				<tr>
					<td><%= empno %></td>
					<td><%= ename %></td>
					<td><%= job %></td>
					<td><%= mgr %></td>
					<td><%= hiredate %></td>
					<td><%= sal %></td>
					<td><%= comm %></td>
					<td><%= deptno %></td>
				</tr>
				<%
			}
		%>
	
	</table>
</body>
</html>