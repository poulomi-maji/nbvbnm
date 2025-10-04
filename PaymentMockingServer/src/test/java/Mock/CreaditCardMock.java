package Mock;

import org.apache.commons.lang3.StringUtils;

import com.jayway.jsonpath.JsonPath;

//import bsh.StringUtil;
import spark.Spark;

public class CreaditCardMock {

	public static void main(String[] args) {
		
		Spark.port(8889);
		Spark.post("/credit-card", (req,res)->{
		String response = "";	
			String card = JsonPath.read(req.body().toString(), "$.creditcard");
			if(StringUtils.equalsAny(card,"1234567891234","1234567891235")) {
				response = "{\"ststus\":\"Payment success\"}";
				res.status(200);
			}else {
				response = "{\"ststus\":\"Payment failed\"}";
				res.status(404);
			}
			res.type("application/json");
			return response;
		});
		System.out.println("========Runing....=========");
		
		

	}

}
