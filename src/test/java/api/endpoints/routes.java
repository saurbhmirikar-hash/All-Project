package api.endpoints;

/*
Swagger URI --->https:petstore.swagger.io

create user(Post) : https://petstore.swagger.io/v2/user/
Get user(Get) : https://petstore.swagger.io/v2/user/{username}
Update user(Put) : https://petstore.swagger.io/v2/user/{username}
Delete user(Delete) : https://petstore.swagger.io/v2/user/{username}
				*/
public class routes {

	public static String base_url="https://petstore.swagger.io/v2";
	
	//user module 
	
	public static String post_url= base_url+"/user";
	public static String get_url= base_url+"/user/{username}";
	public static String update_url= base_url+"/user/{username}";
	public static String delete_url= base_url+"/user/{username}";
	
	//pet module 
//	https://petstore.swagger.io/v2/pet
		public static String pet_post_url= base_url+"/pet";
		public static String pet_get_url= base_url+"/pet/{petId}";
		public static String pet_update_url= base_url+"/pet/{petId}";
		public static String pet_delete_url= base_url+"/pet/{petId}";
		
	//store module 
		
		public static String store_post_url= base_url+"/store/order";
		public static String store_get_url= base_url+"/store/inventory";
		public static String store_update_url= base_url+"/store/order/{orderId}";
		public static String store_delete_url= base_url+"/store/order/{orderId}";
}
