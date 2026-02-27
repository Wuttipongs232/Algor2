void main(){ 
          try (Scanner input = new Scanner(System.in)) {
        IO.print("Enter your name : ");
        String name = input.nextLine();

        IO.print("Enter your Birth : ");
        int YearOfBirth = input.nextInt();

        IO.print("Are you Thai People? (y/n)");
        char answer = input.next().charAt(0);

        IO.print("" + answer); 

        boolean isThaiNationality;
        if (answer == 'y' || answer == 'Y') {
            isThaiNationality = true;
        } else {
            isThaiNationality = false;
        }

        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
        String formattedDate = date.format(formatter);
        int currentYear = Integer.parseInt(formattedDate);
        int age = currentYear - YearOfBirth;

        IO.print("Your name is " + name);
        IO.print("Todat Date : " + age); 

        boolean isEligibleToVote = (age >= 18) && isThaiNationality;

        if (isEligibleToVote) {
            IO.print(" You have the right vote and to serve the nation");
        } else if (age >= 18) {

            IO.print(" You have the right to vote ");
        } else {
            IO.print("You have note the right to vote");
        }
        input.close();
    } catch (InputMismatchException e) {
        IO.print("Input Invalid");
    } 
}

