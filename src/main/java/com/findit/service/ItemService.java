package com.findit.service;

import java.util.List;

import com.findit.dto.ItemDTO;
import com.findit.pojo.CreateItemRequest;

public interface ItemService {
	
	ItemDTO createItem(CreateItemRequest createItemRequest);
	ItemDTO getItemByID(Long itemId);
	List<ItemDTO> getAllItems();


}
