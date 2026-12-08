package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests2 {

	Faker faker;
	User userPayload;
	public Logger logger;
	@BeforeClass
	public void setupData()
	{
		faker=new Faker();
		userPayload=new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logs
		logger=LogManager.getLogger(this.getClass());
	}
	
	@Test (priority=1)
public void	testPostUser()
	{
		logger.info("*******************creating user**********************");
	Response	response=UserEndPoints2.createUser(userPayload);
	response.then().log().all();
	Assert.assertEquals(response.getStatusCode(),200);
		logger.info("*********************User is created***************************");
		
	}

	@Test (priority=2)
public void	testgetUser()
{
		logger.info("*******************geting user**********************");
Response	response=UserEndPoints2.readUser(this.userPayload.getUsername());
response.then().log().all();
Assert.assertEquals(response.getStatusCode(),200);	
logger.info("*******************read user**********************");
}
	@Test (priority=3)
	public void	testupdateUser()
		{
		//update data using payload
		logger.info("*******************updating user**********************");
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		Response	response=UserEndPoints2.updateUser(userPayload,this.userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);	
		
		//checking data after update
		Response	responseAfterupdate=UserEndPoints2.readUser(this.userPayload.getUsername());
		Assert.assertEquals(responseAfterupdate.getStatusCode(),200);
		logger.info("******************* user updated**********************");
		}
	@Test (priority=4)
	public void	testdeleteUser()
	{
		logger.info("*******************deleting user**********************");
	Response	response=UserEndPoints2.deleteUser(this.userPayload.getUsername());
	response.then().log().all();
	Assert.assertEquals(response.getStatusCode(),200);	
	//After delete execution 
	Response	responseafterdelete=UserEndPoints2.deleteUser(this.userPayload.getUsername());
	response.then().log().all();
	System.out.println(responseafterdelete.getStatusCode());
	Assert.assertEquals(response.getStatusCode(),200);	
	logger.info("*******************user deleted**********************");
	
	}
}
