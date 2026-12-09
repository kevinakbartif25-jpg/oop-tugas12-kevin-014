package com.codeway.daoTemplate.sample;

import com.codeway.daoTemplate.dao.GenericDaoImpl;

public class UserDaoImpl extends GenericDaoImpl<Integer, User> {

	public UserDaoImpl() {
		super(User.class, new MyDataSource());
	}

	public User getUserByMobileNo(String mobile) throws Exception {
		return getSingleEntity("mobile=?", mobile);
	}

	public static void main(String[] args) {
		UserDaoImpl userDao = new UserDaoImpl();
		try {
			runCrudLifecycle(userDao);
		} catch (Exception e) {
			System.err.println("Gagal menjalankan operasi CRUD User: " + e.getMessage());
		}
	}

	private static void runCrudLifecycle(UserDaoImpl userDao) throws Exception {
		User newUser = createSampleUser("Kevin Akbar", "kevin@polban.ac.id", "08123456789");
		userDao.save(newUser);

		User createdUser = userDao.get(newUser.getId());
		printUserSummary("=== CREATE ===", createdUser);

		createdUser.setName("Kevin Akbar Updated");
		userDao.update(createdUser);

		User updatedUser = userDao.get(createdUser.getId());
		printUserSummary("\n=== AFTER UPDATE ===", updatedUser);

		userDao.remove(updatedUser.getId());
		verifyUserDeleted(userDao, updatedUser.getId());
	}

	private static User createSampleUser(String name, String email, String mobile) {
		User user = new User();
		user.setName(name);
		user.setEmail(email);
		user.setMobile(mobile);
		return user;
	}

	private static void printUserSummary(String sectionHeader, User user) {
		System.out.println(sectionHeader);
		if (user == null) {
			System.out.println("data : tidak ditemukan");
			return;
		}
		System.out.println("id   : " + user.getId());
		System.out.println("name : " + user.getName());
	}

	private static void verifyUserDeleted(UserDaoImpl userDao, Integer userId) throws Exception {
		User deletedUser = userDao.get(userId);
		System.out.println("\n=== AFTER DELETE ===");
		if (deletedUser == null) {
			System.out.println("data : tidak ditemukan / tidak lagi ada");
		} else {
			System.out.println("data : masih ada (" + deletedUser.getName() + ")");
		}
	}
}
