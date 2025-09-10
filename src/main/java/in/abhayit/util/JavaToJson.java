package in.abhayit.util;

import com.google.gson.Gson;

import in.abhayit.binding.Address;
import in.abhayit.binding.Passanger;

public class JavaToJson {

	public static void main(String[] args) 
//			throws StreamWriteException, DatabindException, IOException 
	{
		
		
		Address address = new Address();
		address.setCity("Pune");
		address.setCountry("India");
		address.setState("Maharashtra");
		
		Passanger pass= new Passanger();
		pass.setName("Rama");
		pass.setFrom("Maharashtra");
		pass.setTo("Hyderabad");
		pass.setGender("Male");
		pass.setAdd(address);
		
		
		//jackSon Api   ..throws declaration lagta 
//		ObjectMapper om= new ObjectMapper();
//		om.writeValue(new File("passanger.json"), pass);
//		System.out.println("Done.................");
		
		
		//Gson Api 
		Gson gson =new Gson();
		String json = gson.toJson(pass);
		System.out.println(json);
		System.out.println("Overrr.......");
		
		
	}

		
}
