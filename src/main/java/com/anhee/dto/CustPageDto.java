package com.anhee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustPageDto {

		private int pageNumber;
		private int pageSize;
		private String filedName;
		private String sortingOrder;
}
