package com.logicalstatementsswitchcases;

import java.util.Scanner;

public class FoodOrderingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String anotherSection;
		double price;
		String item = null;
		double totalStartersVegPrice = 0;
		double totalNonVegStartersPrice = 0;
		int quantity;
		double totalMainCourseVegPrice = 0;
		double totalMainCourseNonVegPrice = 0;
		double totalDrinksPrice = 0;

		do {

			System.out.println("Enter your food item");
			System.out.println("1. Starters");
			System.out.println("2. Main course");
			System.out.println("3. Drinks and bottles");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();

			switch (choice) {

			case 1 -> {
				String checkStarters;

				do {

					System.out.println("Enter your category");
					System.out.println("1. Veg starters");
					System.out.println("2. Non-veg starters");
					int choose = sc.nextInt();

					switch (choose) {

					case 1 -> {
						String veg;

						do {

							System.out.println("\n--- VEG STARTERS ---");
							System.out.println("1. Paneer Tikka - Rs.260");
							System.out.println("2. Paneer Popcorn - Rs.250");
							System.out.println("3. Dahi Ke Kebab - Rs.300");
							System.out.println("Select your starter");
							int starters = sc.nextInt();

							switch (starters) {

							case 1 -> {
								price = 260;
								System.out.println("Paneer Tikka selected");

								do {

									System.out.println("Enter quantity");
									quantity = sc.nextInt();

									if (quantity > 0) {
										double itemTotal = price * quantity;
										System.out.println("Item: Paneer Tikka");
										System.out.println("Price: Rs." + price);
										System.out.println("Quantity: " + quantity);
										System.out.println("Item Total: Rs." + itemTotal);
										totalStartersVegPrice += itemTotal;
										System.out.println("Veg Starters Total: Rs." + totalStartersVegPrice);

									} else {
										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");
									}

								} while (quantity <= 0);
							}

							case 2 -> {
								price = 250;
								System.out.println("Paneer Popcorn selected");

								do {
									System.out.println("Enter quantity");
									quantity = sc.nextInt();
									if (quantity > 0) {
										double itemTotal = price * quantity;
										System.out.println("Item: Paneer Popcorn");
										System.out.println("Price: Rs." + price);
										System.out.println("Quantity: " + quantity);
										System.out.println("Item Total: Rs." + itemTotal);
										totalStartersVegPrice += itemTotal;
										System.out.println("Veg Starters Total: Rs." + totalStartersVegPrice);
									} else {
										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");
									}
								} while (quantity <= 0);
							}

							case 3 -> {
								price = 300;
								System.out.println("Dahi Ke Kebab selected");
								do {
									System.out.println("Enter quantity");
									quantity = sc.nextInt();
									if (quantity > 0) {
										double itemTotal = price * quantity;
										System.out.println("Item: Dahi Ke Kebab");
										System.out.println("Price: Rs." + price);
										System.out.println("Quantity: " + quantity);
										System.out.println("Item Total: Rs." + itemTotal);
										totalStartersVegPrice += itemTotal;
										System.out.println("Veg Starters Total: Rs." + totalStartersVegPrice);
									} else {
										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");
									}
								} while (quantity <= 0);
							}
							default -> System.out.println("Invalid veg starter choice");
							}
							System.out.println("Do you want another veg starter? (y/n)");
							veg = sc.next();
						} while (veg.equalsIgnoreCase("y"));
					}
					case 2 -> {

						String nonVeg;
						do {

							System.out.println("\n--- NON-VEG STARTERS ---");
							System.out.println("1. Chilli Chicken - Rs.450");
							System.out.println("2. Chicken 65 - Rs.320");
							System.out.println("3. Chicken Tikka - Rs.400");
							System.out.println("4. Mutton Pepper Fry - Rs.500");
							System.out.println("5. Apollo Fish - Rs.450");
							System.out.println("Enter your choice");
							int select = sc.nextInt();

							switch (select) {

							case 1 -> {
								price = 450;
								System.out.println("Chilli Chicken selected");
								do {
									System.out.println("Enter quantity");
									quantity = sc.nextInt();
									if (quantity > 0) {
										double itemTotal = price * quantity;
										System.out.println("Item: Chilli Chicken");
										System.out.println("Price: Rs." + price);
										System.out.println("Quantity: " + quantity);
										System.out.println("Item Total: Rs." + itemTotal);
										totalNonVegStartersPrice += itemTotal;
										System.out.println("Non-Veg Starters Total: Rs." + totalNonVegStartersPrice);
									} else {
										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");
									}

								} while (quantity <= 0);
							}

							case 2 -> {
								price = 320;
								System.out.println("Chicken 65 selected");
								do {
									System.out.println("Enter quantity");
									quantity = sc.nextInt();
									if (quantity > 0) {
										double itemTotal = price * quantity;
										System.out.println("Item: Chicken 65");
										System.out.println("Price: Rs." + price);
										System.out.println("Quantity: " + quantity);
										System.out.println("Item Total: Rs." + itemTotal);
										totalNonVegStartersPrice += itemTotal;
										System.out.println("Non-Veg Starters Total: Rs." + totalNonVegStartersPrice);
									} else {
										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");
									}
								} while (quantity <= 0);
							}

							case 3 -> {

								price = 400;
								System.out.println("Chicken Tikka selected");
								do {
									System.out.println("Enter quantity");
									quantity = sc.nextInt();
									if (quantity > 0) {
										double itemTotal = price * quantity;
										System.out.println("Item: Chicken Tikka");
										System.out.println("Price: Rs." + price);
										System.out.println("Quantity: " + quantity);
										System.out.println("Item Total: Rs." + itemTotal);
										totalNonVegStartersPrice += itemTotal;
										System.out.println("Non-Veg Starters Total: Rs." + totalNonVegStartersPrice);
									} else {
										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");
									}

								} while (quantity <= 0);
							}

							case 4 -> {
								price = 500;
								System.out.println("Mutton Pepper Fry selected");
								do {
									System.out.println("Enter quantity");
									quantity = sc.nextInt();

									if (quantity > 0) {

										double itemTotal = price * quantity;

										System.out.println("Item: Mutton Pepper Fry");

										System.out.println("Price: Rs." + price);

										System.out.println("Quantity: " + quantity);

										System.out.println("Item Total: Rs." + itemTotal);

										totalNonVegStartersPrice += itemTotal;

										System.out.println("Non-Veg Starters Total: Rs." + totalNonVegStartersPrice);

									} else {

										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");

									}

								} while (quantity <= 0);

							}

							case 5 -> {

								price = 450;

								System.out.println("Apollo Fish selected");

								do {

									System.out.println("Enter quantity");

									quantity = sc.nextInt();

									if (quantity > 0) {

										double itemTotal = price * quantity;

										System.out.println("Item: Apollo Fish");

										System.out.println("Price: Rs." + price);

										System.out.println("Quantity: " + quantity);

										System.out.println("Item Total: Rs." + itemTotal);

										totalNonVegStartersPrice += itemTotal;

										System.out.println("Non-Veg Starters Total: Rs." + totalNonVegStartersPrice);

									} else {

										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");

									}

								} while (quantity <= 0);

							}

							default -> System.out.println("Invalid non-veg starter choice");

							}

							System.out.println("Do you want another non-veg starter? (y/n)");

							nonVeg = sc.next();

						} while (nonVeg.equalsIgnoreCase("y"));

					}

					default -> System.out.println("Invalid category choice");

					}

					System.out.println("Do you want to order another starter category? (y/n)");

					checkStarters = sc.next();

				} while (checkStarters.equalsIgnoreCase("y"));

				double finalStartersPrice = totalNonVegStartersPrice + totalStartersVegPrice;

				System.out.println("\n===== STARTERS BILL =====");

				System.out.println("Veg Starters Total: Rs." + totalStartersVegPrice);

				System.out.println("Non-Veg Starters Total: Rs." + totalNonVegStartersPrice);

				System.out.println("Final Starters Bill: Rs." + finalStartersPrice);

			}

			case 2 -> {

				String checkMainCourse;

				do {

					System.out.println("\n--- MAIN COURSE ---");

					System.out.println("1. Veg Main Course");

					System.out.println("2. Non-Veg Main Course");

					System.out.println("Enter your category");

					int mainChoice = sc.nextInt();

					switch (mainChoice) {

					case 1 -> {

						String vegMain;

						do {

							System.out.println("\n--- VEG MAIN COURSE ---");

							System.out.println("1. Paneer Butter Masala - Rs.280");

							System.out.println("2. Dal Tadka - Rs.220");

							System.out.println("3. Veg Biryani - Rs.250");

							System.out.println("4. Butter Naan - Rs.60");

							System.out.println("Select your item");

							int vegItem = sc.nextInt();

							switch (vegItem) {

							case 1 -> {

								price = 280;

								item = "Paneer Butter Masala";

							}

							case 2 -> {

								price = 220;

								item = "Dal Tadka";

							}

							case 3 -> {

								price = 250;

								item = "Veg Biryani";

							}

							case 4 -> {

								price = 60;

								item = "Butter Naan";

							}

							default -> {

								price = -1;

								item = "";

							}

							}

							if (price != -1) {

								do {

									System.out.println("Enter quantity");

									quantity = sc.nextInt();

									if (quantity > 0) {

										double itemTotal = price * quantity;

										System.out.println("item :" + item);

										System.out.println("Price: Rs." + price);

										System.out.println("Quantity: " + quantity);

										System.out.println("Item Total: Rs." + itemTotal);

										totalMainCourseVegPrice += itemTotal;

										System.out.println("Veg Main Course Total: Rs." + totalMainCourseVegPrice);

									} else {

										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");

									}

								} while (quantity <= 0);

							} else {

								System.out.println("Invalid veg item choice");

							}

							System.out.println("Do you want another veg item? (y/n)");

							vegMain = sc.next();

						} while (vegMain.equalsIgnoreCase("y"));

					}

					case 2 -> {

						String nonVegMain;

						do {

							System.out.println("\n--- NON-VEG MAIN COURSE ---");

							System.out.println("1. Chicken Curry - Rs.320");

							System.out.println("2. Butter Chicken - Rs.380");

							System.out.println("3. Chicken Biryani - Rs.300");

							System.out.println("4. Mutton Biryani - Rs.420");

							System.out.println("Select your item");

							int nonVegItem = sc.nextInt();

							switch (nonVegItem) {

							case 1 -> {

								price = 320;

								item = "Chicken Curry";

							}

							case 2 -> {

								price = 380;

								item = "Butter Chicken";

							}

							case 3 -> {

								price = 300;

								item = "Chicken Biryani";

							}

							case 4 -> {

								price = 420;

								item = "Mutton Biryani";

							}

							default -> {

								price = -1;

								item = "";

							}

							}

							if (price != -1) {

								do {

									System.out.println("Enter quantity");

									quantity = sc.nextInt();

									if (quantity > 0) {

										double itemTotal = price * quantity;

										System.out.println("Item: " + item);

										System.out.println("Price: Rs." + price);

										System.out.println("Quantity: " + quantity);

										System.out.println("Item Total: Rs." + itemTotal);

										totalMainCourseNonVegPrice += itemTotal;

										System.out

												.println("Non-Veg Main Course Total: Rs." + totalMainCourseNonVegPrice);

									} else {

										System.out.println("Invalid quantity. Please enter a quantity greater than 0.");

									}

								} while (quantity <= 0);

							} else {

								System.out.println("Invalid non-veg item choice");

							}

							System.out.println("Do you want another non-veg item? (y/n)");

							nonVegMain = sc.next();

						} while (nonVegMain.equalsIgnoreCase("y"));

					}

					default -> System.out.println("Invalid main course category");

					}

					System.out.println("Do you want another main course category? (y/n)");

					checkMainCourse = sc.next();

				} while (checkMainCourse.equalsIgnoreCase("y"));

				double finalMainCoursePrice = totalMainCourseVegPrice + totalMainCourseNonVegPrice;

				System.out.println("\n===== MAIN COURSE BILL =====");

				System.out.println("Veg Total: Rs." + totalMainCourseVegPrice);

				System.out.println("Non-Veg Total: Rs." + totalMainCourseNonVegPrice);

				System.out.println("Main Course Total: Rs." + finalMainCoursePrice);

			}

			case 3 -> {

				String checkDrinks;

				do {

					System.out.println("\n--- DRINKS AND WATER BOTTLES ---");

					System.out.println("1. Coca-Cola - Rs.60");

					System.out.println("2. Sprite - Rs.60");

					System.out.println("3. Fresh Lime Soda - Rs.80");

					System.out.println("4. Orange Juice - Rs.100");

					System.out.println("5. Mineral Water 500ml - Rs.20");

					System.out.println("6. Mineral Water 1 Litre - Rs.30");

					System.out.println("7. Mineral Water 2 Litre - Rs.50");

					System.out.println("Select your drink");

					int drinkChoice = sc.nextInt();

					switch (drinkChoice) {

					case 1 -> {

						price = 60;

						item = "Coca-Cola";

					}

					case 2 -> {

						price = 60;

						item = "Sprite";

					}

					case 3 -> {

						price = 80;

						item = "Fresh Lime Soda";

					}

					case 4 -> {

						price = 100;

						item = "Orange Juice";

					}

					case 5 -> {

						price = 20;

						item = "Mineral Water 500ml";

					}

					case 6 -> {

						price = 30;

						item = "Mineral Water 1 Litre";

					}

					case 7 -> {

						price = 50;

						item = "Mineral Water 2 Litre";

					}

					default -> {

						price = -1;

						item = "";

					}

					}

					if (price != -1) {

						do {

							System.out.println("Enter quantity");

							quantity = sc.nextInt();

							if (quantity > 0) {

								double itemTotal = price * quantity;

								System.out.println("Item: " + item);

								System.out.println("Price: Rs." + price);

								System.out.println("Quantity: " + quantity);

								System.out.println("Item Total: Rs." + itemTotal);

								totalDrinksPrice += itemTotal;

								System.out.println("Drinks and Bottles Total: Rs." + totalDrinksPrice);

							} else {

								System.out.println("Invalid quantity. Please enter a quantity greater than 0.");

							}

						} while (quantity <= 0);

					} else {

						System.out.println("Invalid drink choice");

					}

					do {
						System.out.println("Do you want another drink or water bottle? (y/n)");
						checkDrinks = sc.next();

						if (!checkDrinks.equalsIgnoreCase("y") && !checkDrinks.equalsIgnoreCase("n")) {
							System.out.println("Invalid input. Please enter y or n.");
						}
					} while (!checkDrinks.equalsIgnoreCase("y") && !checkDrinks.equalsIgnoreCase("n"));

				} while (checkDrinks.equalsIgnoreCase("y"));

				System.out.println("\n===== DRINKS BILL =====");

				System.out.println("Drinks and Bottles Total: Rs." + totalDrinksPrice);

			}

			default -> System.out.println("Invalid main menu choice");

			}

			System.out.println("Do you want to move to another section? (y/n)");

			anotherSection = sc.next();

		} while (anotherSection.equalsIgnoreCase("y"));

		double hotelBill = totalStartersVegPrice + totalNonVegStartersPrice + totalMainCourseVegPrice

				+ totalMainCourseNonVegPrice + totalDrinksPrice;

		System.out.println("\n===== hotel  BILL =====");

		System.out.println("totalStartersVegPrice: Rs." + totalStartersVegPrice);

		System.out.println("totalNonVegStartersPrice: Rs." + totalNonVegStartersPrice);

		System.out.println("totalMainCourseVegPrice Total: Rs." + totalMainCourseVegPrice);

		System.out.println("totalMainCourseNonVegPrice: Rs." + totalMainCourseNonVegPrice);

		System.out.println("totalDrinksPrice: Rs." + totalDrinksPrice);

		System.out.println("Grand Total: Rs." + hotelBill);

		sc.close();

	}

}
