package com.transaction.moneytransfersystem.mapper;

import com.transaction.moneytransfersystem.entity.User;
import com.transaction.moneytransfersystem.resource.request.UserRequest;
import com.transaction.moneytransfersystem.resource.response.UserResponse;

import java.util.Collections;
import java.util.List;

public class UserMapper {

	private UserMapper() {
	}

	public static UserResponse toResponse(User user) {
		if (user == null) {
			return null;
		}
		return UserResponse.builder()
				.id(user.getId())
				.firstName(user.getFirstName())
				.lastName(user.getLastName())
				.email(user.getEmail())
				.phoneNumber(user.getPhoneNumber())
				.build();
	}

	public static List<UserResponse> toResponseList(List<User> users) {
		if (users == null || users.isEmpty()) {
			return Collections.emptyList();
		}

		return users.stream()
				.map(UserMapper::toResponse)
				.toList();
	}

	public static User toEntity(UserRequest request) {
		if (request == null) {
			return null;
		}

		User user = new User();
		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setEmail(request.getEmail());
		user.setPhoneNumber(request.getPhoneNumber());
		return user;
	}

	public static void updateEntity(User user, UserRequest request) {
		if (user == null || request == null) {
			return;
		}

		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setEmail(request.getEmail());
		user.setPhoneNumber(request.getPhoneNumber());
	}
}
