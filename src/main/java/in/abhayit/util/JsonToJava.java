package in.abhayit.util;

import java.io.FileNotFoundException;
import java.io.FileReader;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;

import in.abhayit.binding.Passanger;

public class JsonToJava {

	public static void main(String[] args) throws JsonSyntaxException, JsonIOException, FileNotFoundException
//			throws StreamReadException, DatabindException, IOException 
	{
		
		//Jackson Api
//		ObjectMapper mapper = new ObjectMapper();
//		Passanger pass = mapper.readValue( new File("Passanger.json"), Passanger.class);
//		System.out.println(pass	);
//		System.out.println("Doneee....");
		
		//Gson Api 
		
	Gson gson = new Gson();
	Passanger fromJson = gson.fromJson(new FileReader("Passanger.json"), Passanger.class);
	System.out.println(fromJson);
		
	}
}
