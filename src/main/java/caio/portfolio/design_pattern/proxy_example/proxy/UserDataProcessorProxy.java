package caio.portfolio.design_pattern.proxy_example.proxy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import caio.portfolio.design_pattern.proxy_example.model.DataProcessor;
import lombok.RequiredArgsConstructor;

@Primary
@Service
@RequiredArgsConstructor
public class UserDataProcessorProxy implements DataProcessor {

	@Qualifier("userDataProcessor")
	private final DataProcessor dataProcessor;
	
	private final Map<Long, String> cache = new ConcurrentHashMap<>();

	@Override
	public String process(Long key) {
		System.out.println("Serviço interceptado pelo proxy.");
		if(cache.containsKey(key)) 
			return cache.get(key);
		String data = dataProcessor.process(key);
		cache.put(key, data);
		return data;
	}
}