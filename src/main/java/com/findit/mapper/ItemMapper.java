package com.findit.mapper;

import java.util.List;

import com.findit.dto.ItemDTO;
import com.findit.dto.UserDTO;
import com.findit.entity.Item;
import com.findit.entity.User;

public class ItemMapper {
	
	public static Item toItemEntity(ItemDTO itemDTO, User reportedBy) {
		
		Item item = new Item();
		
		item.setItemName(itemDTO.getItemName());
		item.setDescription(itemDTO.getDescription());
		item.setStatus(itemDTO.getStatus());
		item.setLocation(itemDTO.getLocation());
		item.setReportedAt(itemDTO.getReportedAt());
		item.setReportedBy(reportedBy);
		
		return item;
	}
	
	public static ItemDTO toItemDTO(Item item) {
		
		ItemDTO itemDTO = new ItemDTO();
		
		itemDTO.setItemId(item.getItemId());
		itemDTO.setItemName(item.getItemName());
		itemDTO.setDescription(item.getDescription());
		itemDTO.setStatus(item.getStatus());
		itemDTO.setLocation(item.getLocation());
		itemDTO.setReportedAt(item.getReportedAt());
		
		UserDTO userDTO = new UserDTO();
		userDTO.setUserId(item.getReportedBy().getUserId());
		userDTO.setName(item.getReportedBy().getName());
		userDTO.setEmail(item.getReportedBy().getEmail());
		userDTO.setRole(item.getReportedBy().getRole());
		
		itemDTO.setReportedBy(userDTO);
		
		return itemDTO;
		
	}
	
	  public static List<ItemDTO> toItemDTOList(List<Item> items) {
	        return items.stream()
	                    .map(ItemMapper::toItemDTO)
	                    .toList();
	  }
	
	

}
