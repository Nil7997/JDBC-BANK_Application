package Bank.implement__Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import Bank.InterFace_Service.rbi;
import Bank.configure.DBconnection;
import Bank.model.account;

public class ICICI implements rbi {
	static {
		System.out.println("----------***** Welcome To ICICI Bank *****----------");
	}

	account ac = null;
	Scanner sc = new Scanner(System.in);

	@Override
	public void createAccount() throws Exception {
		ac = new account();
		System.out.print("Enter Account Number: ");
		ac.setAcno(sc.nextInt());
		sc.nextLine();

		System.out.print("Enter Name: ");
		ac.setName(sc.nextLine());

		System.out.print("Enter Address: ");
		ac.setAddress(sc.nextLine());

		System.out.print("Enter Aadhar No: ");
		ac.setAadharno(sc.nextLong());

		System.out.print("Enter PAN No: ");
		ac.setPanno(sc.next());

		System.out.print("Enter Mobile No: ");
		ac.setMobileno(sc.nextLong());

		System.out.print("Enter Gender: ");
		ac.setGender(sc.next());

		System.out.print("Enter Opening Balance: ");
		ac.setBalance(sc.nextDouble());

		try (Connection con = DBconnection.getConnection();
				PreparedStatement pr = con.prepareStatement("INSERT INTO Account VALUES (?,?,?,?,?,?,?,?)")) {
			pr.setInt(1, ac.getAcno());
			pr.setString(2, ac.getName());
			pr.setString(3, ac.getAddress());
			pr.setLong(4, ac.getAadharno());
			pr.setString(5, ac.getPanno());
			pr.setLong(6, ac.getMobileno());
			pr.setString(7, ac.getGender());
			pr.setDouble(8, ac.getBalance());
			pr.executeUpdate();
		}
		System.out.println("✅ Account Created Successfully!");
	}

	@Override
	public void viewAccountDetails() throws Exception {
		System.out.print("Enter Account Number: ");
		int acno = sc.nextInt();

		try (Connection con = DBconnection.getConnection();
				PreparedStatement pr = con.prepareStatement("SELECT * FROM Account WHERE acno=?")) {
			pr.setInt(1, acno);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				System.out.println("Account Number: " + rs.getInt(1));
				System.out.println("Name: " + rs.getString(2));
				System.out.println("Address: " + rs.getString(3));
				System.out.println("Aadhar: " + rs.getLong(4));
				System.out.println("PAN: " + rs.getString(5));
				System.out.println("Mobile: " + rs.getLong(6));
				System.out.println("Gender: " + rs.getString(7));
				System.out.println("Balance: ₹" + rs.getDouble(8));
			} else {
				System.out.println("❌ Account not found!");
			}
		}
	}

	@Override
	public void depositeMoney() throws Exception {
		System.out.print("Enter Account Number: ");
		int acno = sc.nextInt();

		try (Connection con = DBconnection.getConnection();
				PreparedStatement pr = con.prepareStatement("SELECT balance FROM Account WHERE acno=?")) {
			pr.setInt(1, acno);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				double balance = rs.getDouble(1);
				System.out.print("Enter Deposit Amount: ");
				double amt = sc.nextDouble();
				balance += amt;

				try (PreparedStatement upd = con.prepareStatement("UPDATE Account SET balance=? WHERE acno=?")) {
					upd.setDouble(1, balance);
					upd.setInt(2, acno);
					upd.executeUpdate();
				}
				System.out.println("✅ Amount Deposited! New Balance: ₹" + balance);
			} else {
				System.out.println("❌ Account not found!");
			}
		}
	}

	@Override
	public void withdrawal() throws Exception {
		System.out.print("Enter Account Number: ");
		int acno = sc.nextInt();

		try (Connection con = DBconnection.getConnection();
				PreparedStatement pr = con.prepareStatement("SELECT balance FROM Account WHERE acno=?")) {
			pr.setInt(1, acno);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				double balance = rs.getDouble(1);
				System.out.print("Enter Withdrawal Amount: ");
				double amt = sc.nextDouble();

				if (amt > balance) {
					System.out.println("❌ Insufficient Balance!");
				} else {
					balance -= amt;
					try (PreparedStatement upd = con.prepareStatement("UPDATE Account SET balance=? WHERE acno=?")) {
						upd.setDouble(1, balance);
						upd.setInt(2, acno);
						upd.executeUpdate();
					}
					System.out.println("✅ Withdrawal Successful! Remaining Balance: ₹" + balance);
				}
			} else {
				System.out.println("❌ Account not found!");
			}
		}
	}

	@Override
	public void showBalance() throws Exception {
		System.out.print("Enter Account Number: ");
		int acno = sc.nextInt();

		try (Connection con = DBconnection.getConnection();
				PreparedStatement pr = con.prepareStatement("SELECT balance FROM Account WHERE acno=?")) {
			pr.setInt(1, acno);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				System.out.println("💰 Current Balance: ₹" + rs.getDouble(1));
			} else {
				System.out.println("❌ Account not found!");
			}
		}
	}

	@Override
	public void updateMobileNumber() throws Exception {
		System.out.print("Enter Account Number: ");
		int acno = sc.nextInt();

		System.out.print("Enter New Mobile Number: ");
		long newMobile = sc.nextLong();

		try (Connection con = DBconnection.getConnection();
				PreparedStatement pr = con.prepareStatement("UPDATE Account SET mobileno=? WHERE acno=?")) {
			pr.setLong(1, newMobile);
			pr.setInt(2, acno);
			int rows = pr.executeUpdate();
			if (rows > 0) {
				System.out.println("✅ Mobile Number Updated Successfully!");
			} else {
				System.out.println("❌ Account not found!");
			}
		}
	}

	@Override
	public void updateAddress() throws Exception {
		System.out.print("Enter Account Number: ");
		int acno = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter New Address: ");
		String newAddress = sc.nextLine();

		try (Connection con = DBconnection.getConnection();
				PreparedStatement pr = con.prepareStatement("UPDATE Account SET address=? WHERE acno=?")) {
			pr.setString(1, newAddress);
			pr.setInt(2, acno);
			int rows = pr.executeUpdate();
			if (rows > 0) {
				System.out.println("✅ Address Updated Successfully!");
			} else {
				System.out.println("❌ Account not found!");
			}
		}
	}
}