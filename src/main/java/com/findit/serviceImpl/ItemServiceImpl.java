package com.findit.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.findit.dto.CreateItemRequest;
import com.findit.dto.ItemDTO;
import com.findit.entity.Item;
import com.findit.entity.User;
import com.findit.mapper.ItemMapper;
import com.findit.repository.ItemRepository;
import com.findit.repository.UserRepository;
import com.findit.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService{
	
	private ItemRepository itemRepository;
	private UserRepository userRepository;
	
	
	
	public ItemServiceImpl(ItemRepository itemRepository, UserRepository userRepository) {
		super();
		this.itemRepository = itemRepository;
		this.userRepository = userRepository;
	}



	public ItemDTO createItem(CreateItemRequest createItemRequest) {
		
		User user = userRepository.findById(createItemRequest.getReportedBy())
				.orElseThrow(() -> new RuntimeException("User not found"));
		
	
		Item item = new Item();
		item.setItemName(createItemRequest.getItemName());
		item.setDescription(createItemRequest.getDescription());
		item.setStatus(createItemRequest.getStatus());
		item.setLocation(createItemRequest.getLocation());
		item.setReportedBy(user);
		
		Item savedItem = itemRepository.save(item);
		
		return ItemMapper.toItemDTO(savedItem);
	}
	
	public ItemDTO getItemByID(Long itemId) {
		
		Item itemByID = itemRepository.findById(itemId)
				.orElseThrow(() -> new RuntimeException("Item not found"));
		return ItemMapper.toItemDTO(itemByID);
		
	}
	
	
	public List<ItemDTO> getAllItems() {
		
		List<Item> allItems = itemRepository.findAll();
		
		return ItemMapper.toItemDTOList(allItems);
		
	}
	
	public 	String updateItem(CreateItemRequest createItemRequest) {
		return "Item is created";
	}
}
