class Account
{
	private int account_Number;
	private String account_Holder_Name;
	private String ifsc_code;
	private Double balance;
	private String micr;
	public int getAccount_Number()
	{
		return account_Number;
	}
	public double getBalance()
	{
		return balance;
	}
	public void setBalance(double balance)
	{
		this.balance = balance;
	}
	public String getAccount_Holder_Name()
	{
		return account_Holder_Name;
	}
	public void setAccount_Holder_Name(String account_Holder_Name)
	{
		this.account_Holder_Name = account_Holder_Name;
	}
	public String getIfsc()
	{
		return ifsc_code;
	}
	public String getMicr()
	{
		return micr;
	}
}
public class Bank
{
	public static void main(String[] args)
	{
	}
}



