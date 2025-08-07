package com.example.demo.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.bean.PublicationBean;

@FeignClient(name = "PUBLICATIONSERVICE-1")
public interface PublicationProxyService {
	@GetMapping("/publication/{id}")
	public PublicationBean findPublicationById(@PathVariable(name = "id") Long id);
}
