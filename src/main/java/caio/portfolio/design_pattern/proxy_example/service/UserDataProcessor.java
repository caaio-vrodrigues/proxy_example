package caio.portfolio.design_pattern.proxy_example.service;

import org.springframework.stereotype.Service;

import caio.portfolio.design_pattern.proxy_example.model.DataProcessor;

@Service("userDataProcessor")
public class UserDataProcessor implements DataProcessor {

	@Override
	public String process(Long key) {
		String result;
		try {
			System.out.println("Processando dados no serviço real.");	
			result = "'id': '"+key+"'; 'data': 'exemplo de dados'.";
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {
			System.out.println("Falha inesperada");
			return null;
		}
		return result;
	}
}