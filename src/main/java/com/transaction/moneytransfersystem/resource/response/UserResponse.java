package com.transaction.moneytransfersystem.resource.response;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class UserResponse {
	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
}
