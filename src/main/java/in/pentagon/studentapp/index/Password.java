package in.pentagon.studentapp.index;

import java.util.Scanner;

import in.pentagon.studentapp.dao.StudentDAO;
import in.pentagon.studentapp.dao.StudentDAOImpl;
import in.pentagon.studentapp.dto.Student;

public class Password {
	public static void reset(Student s) {
		Scanner sc=new Scanner(System.in);
		StudentDAO sdao = new StudentDAOImpl();
		System.out.println("Enter the Phone number");
		long phone = sc.nextLong();
		System.out.println("Enter the MailId");
		String mail = sc.next();
		if(s.getPhone()==phone && s.getMail().equals(mail)){ //validation
			System.out.println("Set the new Password");
			String pass = sc.next();
			System.out.println("Confirm the password");
			String confirm = sc.next();
			if(pass.equals(confirm)){
				s.setPassword(pass);
				 boolean res = sdao.updateStudent(s);
				 if(res){
					 System.out.println("Updated successfully");
				 }
				 else{
					 System.out.println("failed to update password");
				 }
			}
			else{
				System.out.println("password mismatched");
			}
		}
		else{
			System.out.println("Incorrect phone number or mail id");
		}	
	}
	
	public static void forgot() {
		Scanner sc=new Scanner(System.in);
		StudentDAO sdao = new StudentDAOImpl();
		System.out.println("Enter the Phone number");
		long phone = sc.nextLong();
		System.out.println("Enter the MailId");
		String mail = sc.next();
		Student s=sdao.getStudent(phone, mail);
		if(s!=null){//validation
			System.out.println("Set the new Password");
			String pass = sc.next();
			System.out.println("Confirm the password");
			String confirm = sc.next();
			if(pass.equals(confirm)){
				s.setPassword(pass);
				 boolean res = sdao.updateStudent(s);
				 if(res){
					 System.out.println("Password updated successfully");
				 }
				 else{
					 System.out.println("Failed to update the password");
				 }
			}
			else{
				System.out.println("Password mismatch!!");
			}
		}
		else{
			System.out.println("Incorrect Phone number or MailId");
		}	
	}	
}
