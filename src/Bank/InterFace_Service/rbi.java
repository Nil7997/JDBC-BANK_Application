package Bank.InterFace_Service;

public interface rbi {
	void createAccount() throws Exception;

	void viewAccountDetails() throws Exception;

	void depositeMoney() throws Exception;

	void withdrawal() throws Exception;

	void showBalance() throws Exception;

	void updateMobileNumber() throws Exception;

	void updateAddress() throws Exception;
}