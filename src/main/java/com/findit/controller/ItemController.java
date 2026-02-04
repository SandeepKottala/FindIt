package com.findit.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.findit.dto.ItemDTO;
import com.findit.pojo.CreateItemRequest;
import com.findit.service.ItemService;

@RestController
@RequestMapping("api/items")
public class ItemController {
	
	private ItemService itemService;

	public ItemController(ItemService itemService) {
		
		this.itemService = itemService;
	}

	@PostMapping
	public ResponseEntity<ItemDTO> createItem(@RequestBody CreateItemRequest createItemRequest) {
		
		ItemDTO itemCreated = itemService.createItem(createItemRequest);
		
		/*return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body(itemCreated);*/
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(itemCreated);
		
	}
	
	@GetMapping("/{itemId}")
	public ResponseEntity<ItemDTO> getItemByID(@PathVariable Long itemId) {
		
		ItemDTO itemByID = itemService.getItemByID(itemId);
		
		return ResponseEntity.ok(itemByID);
	}
	
	@GetMapping
	public List<ItemDTO> getAllItems() {
		
		List<ItemDTO> itemDTO = itemService.getAllItems();
		
		return itemDTO;
		
	}
 }
