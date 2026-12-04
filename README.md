# Tacoholic

Tacoholic is a Java 17 console app for taking orders at a taco shop. It was built as a Pluralsight capstone. Customers can build a taco, add drinks or chips and salsa, and review their order before confirming it.

You can also open the Maven project in IntelliJ IDEA, select JDK 17, and run `com.pluralsight.Main`. The application uses the Java standard library.

## Try an order

1. Select **New Order**, then **Add Taco**. Choose **Single**, **Corn**, **Carne Asada**, and **Cotija**. Say yes to both extras. Enter `0` to finish each menu for regular toppings, sauces, and sides. Say no to covering the taco with salsa and queso.
2. Select **Add Drink** and order a **Medium** horchata.
3. Select **Add Chips & Salsa** and choose **Salsa Verde**.
4. Select **Checkout** to see the item counts, details, and total. Select **Confirm Order** to print and save the receipt.

| Item | Price |
| --- | ---: |
| Single taco with extra carne asada and extra cotija | $6.05 |
| Medium horchata | $2.50 |
| Chips with salsa verde | $1.50 |
| **Total** | **$10.05** |

Confirmed orders are saved as plain-text receipts in `receipts/`, relative to the working directory. Receipt filenames use the format `yyyyMMdd-HHmmss.txt`. An empty or cancelled order does not produce a receipt.

## How it works

- `UserInterface` displays the menus and collects the customer's choices.
- `Taco`, `Drink`, and `ChipsAndSalsa` extend `Product` and calculate their own prices. A taco's price depends on its size, meat, cheese, and any extra portions. Regular toppings are free.
- `Order` holds the products and sums their prices at checkout.
- `Receipt` formats the order details and total. `ReceiptManager` saves and reads receipt files with `FileWriter` and `FileReader`.

## UML diagram

![Tacoholic UML class diagram](src/main/java/com/pluralsight/Documentation/Diagrams/Diagram%20used.svg)

## Planned feature

**Signature Tacos** would give customers a choice of preset recipes, such as Street Tacos or the Super Burrito, that they could customize before adding to the order.

**Manager view** would give the hablity to a manager to see hours worked and who was getting overtime hours, login in into a view that only managers can see and also looking at the day's sales

**Making UserInterface nonstatic** As a result of a code review,I ended up having a great suggestion form my instructor saying that would be nice to have a non static UserInterface that way we could prepare the program for scalability making available the possibility of having two screens and helping me to learn a little about multithreaded programming.
