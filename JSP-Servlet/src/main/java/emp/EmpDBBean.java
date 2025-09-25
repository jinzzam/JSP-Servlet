package emp;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import javax.naming.InitialContext;
import javax.sql.DataSource;

public class EmpDBBean {
	private static EmpDBBean instance = new EmpDBBean();
	
	public static EmpDBBean getInstance() {
		return instance;
	}
	
	public Connection getConnection() throws Exception {
		return ((DataSource) (new InitialContext().lookup("java:comp/env/jdbc/oracle"))).getConnection();
	}
	
	public ArrayList<EmpBean> showTable() {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs=null;
		ArrayList<EmpBean> empList = new ArrayList<>();
		EmpBean emp;
		
		String sql="select empno, ename, job, mgr, hiredate, sal, comm, deptno from emp";
		try {
			conn = getConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);
			
			
			while (rs.next()) {//아이디가 일치하는 로우 존재
				emp = new EmpBean();
				
				emp.setEmpno(rs.getString("empno"));
				emp.setEname(rs.getString("ename"));
				emp.setJob(rs.getString("job"));
				emp.setMgr(rs.getString("mgr"));
				emp.setHiredate(rs.getString("hiredate"));
				emp.setSal(rs.getString("sal"));
				emp.setComm(rs.getString("comm"));
				emp.setDeptno(rs.getString("deptno"));
				
				empList.add(emp);
			} 
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if (rs != null) rs.close();
				if (stmt != null) stmt.close();
				if (conn != null) conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return empList;
	}
}
