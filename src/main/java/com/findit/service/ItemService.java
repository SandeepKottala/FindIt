package com.findit.service;

import java.util.List;

import com.findit.dto.CreateItemRequest;
import com.findit.dto.ItemDTO;

public interface ItemService {
	
	ItemDTO createItem(CreateItemRequest createItemRequest);
	ItemDTO getItemByID(Long itemId);
	List<ItemDTO> getAllItems();
	String updateItem(CreateItemRequest createItemRequest);

}
