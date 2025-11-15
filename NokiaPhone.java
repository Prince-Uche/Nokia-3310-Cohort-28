import java.util.Scanner;
public class NokiaPhone{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    System.out.println("***** Nokia menu map *****");

    System.out.println(">> List of menu functions <<");

    System.out.println("1. Phone book 📗");

    System.out.println("2. Messages 📨");
    
    System.out.println("3. Chat 💬");

    System.out.println("4. Call register 📖");
    
    System.out.println("5. Tones 🎶");

    System.out.println("6. Settings ⚙️");

    System.out.println("7. Call divert 📵");

    System.out.println("8. Games 🎮");

    System.out.println("9. Calculator 🖩");
    
    System.out.println("10. Reminders ⏰");

    System.out.println("11. Clock 🕕");

    System.out.println("12. Profiles 👤");

    System.out.println("13. Sim services 🟨");
 
    System.out.println("Enter a number to select an option:");
    int selectOption = input.nextInt();
    switch (selectOption){
      case 1:
        System.out.println("***PHONE BOOK 📗***");
        System.out.println("1. Search");
        System.out.println("2. Service Nos.");
        System.out.println("3. Add name");
        System.out.println("4. Erase");
        System.out.println("5. Edit");
        System.out.println("6. Assign tone");
        System.out.println("7 Send b\'card");
        System.out.println("8. Options");
        System.out.println("9. Speed dials");
        System.out.println("10. Voice tags");
    System.out.println("Enter a number to select an option:");
    int phoneBook = input.nextInt();
        switch (phoneBook){
        case 1:
            System.out.println("Searching....");
            break;
        case 2:
            System.out.println("Pending...");
            break;
        case 3:
            System.out.println("Pending...");
            break;
        case 4:
            System.out.println("Pending...");
            break;
        case 5:
            System.out.println("Pending...");
            break;
        case 6:
            System.out.println("Pending...");
            break;
        case 7:
            System.out.println("Pending...");
            break;
        case 8:
                System.out.println("1. Type of view");
                System.out.println("2. Memory status");
    System.out.println("Enter a number to select an option:");
    int options = input.nextInt();
                switch (options){
                case 1:
                    System.out.println("Pending...");
                    break;
                case 2:
                    System.out.println("Pending...");
                    break;
                default:
                System.out.println("Invalid option"); 
}
        break;
        case 9:
            System.out.println("Pending...");
            break;
        case 10:
            System.out.println("Pending...");
            break;
        default:
            System.out.println("Invalid option");         
    
} 
        break;
     case 2:
        System.out.println("***MESSAGES 📨***");
        System.out.println("1. Write messages");
        System.out.println("2. Inbox");
        System.out.println("3. Outbox");
        System.out.println("4. Picture messages");
        System.out.println("5. Templates");
        System.out.println("6. Smileys");
        System.out.println("7. Message settings");
        System.out.println("8. Info service");
        System.out.println("9. Voice mailbox number");
        System.out.println("10.Service command editor");
    System.out.println("Enter a number to select an option:");
    int messages = input.nextInt();
        switch (messages){
        case 1: 
            System.out.println("Pending....");
            break;
        case 2:
            System.out.println("Pending....");
            break;
        case 3:
            System.out.println("Pending....");
            break;
        case 4:
            System.out.println("Pending....");
            break;
        case 5:
            System.out.println("Pending....");
            break;
        case 6:
            System.out.println("Pending....");
            break;
        case 7:
            System.out.println("1. Set 1");
            System.out.println("2. Common");
    System.out.println("Enter a number to select an option:");
    int messageSettings = input.nextInt();
            switch (messageSettings){
            case 1: 
            System.out.println("1. Message centre number");
            System.out.println("2. Message sent as");
            System.out.println("3. Message validity");
    System.out.println("Enter a number to select an option:");
    int set1 = input.nextInt();
            switch (set1){
            case 1:
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            case 3:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
            break;
}           
            case 2:
            System.out.println("1. Delivery reports");
            System.out.println("2. Reply via same centre");
            System.out.println("3. Character support");
    System.out.println("Enter a number to select an option:");
    int common = input.nextInt();
            switch (common){
            case 1:
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            case 3:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
}                     
}
        break;
        case 8:
            System.out.println("Pending....");
            break;
        case 9:
            System.out.println("Pending....");
            break;
        case 10:
            System.out.println("Pending....");
            break;
        default:
            System.out.println("Invalid option");
}
    break;
    case 3:
    System.out.println("No option available");
    break;

    case 4: 
    System.out.println("*** CALL REGISTER 📖 ***");
        System.out.println("1. Missed calls");
        System.out.println("2. Received calls");
        System.out.println("3. Dialled numbers");
        System.out.println("4. Erase recent call lists");
        System.out.println("5. Show call duration");
        System.out.println("6. Show call costs");
        System.out.println("7. Call cost settings");
        System.out.println("8. Prepaid credit");
    int callRegister = input.nextInt();
        switch (callRegister){
        case 1: 
            System.out.println("Pending....");
            break;
        case 2:
            System.out.println("Pending....");
            break;
        case 3:
            System.out.println("Pending....");
            break;
        case 4:
            System.out.println("Pending....");
            break;
        case 5:
            System.out.println("1. Last call duration");
            System.out.println("2. All calls\' duration ");
            System.out.println("3. Recieved calls\' duration");
            System.out.println("4. Dialled calls\' duration");
            System.out.println("5. Clear timers");
    System.out.println("Enter a number to select an option:");
    int showCallduration = input.nextInt();
            switch (showCallduration){
            case 1: 
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            case 3:
            System.out.println("Pending....");
            break;
            case 4:
            System.out.println("Pending....");
            break;
            case 5:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
}
        break;
        case 6:
            System.out.println("1. Last call cost");
            System.out.println("2. All calls\' cost");
            System.out.println("3. Clear counters");
    System.out.println("Enter a number to select an option:");
    int showCallcosts = input.nextInt();
            switch (showCallcosts){
            case 1: 
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            case 3:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
}            
        break;
        case 7:
            System.out.println("1. Call cost limit");
            System.out.println("2. Show costs in");
    System.out.println("Enter a number to select an option:");
    int callCostsettings = input.nextInt();
            switch (callCostsettings){
            case 1: 
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
}                              
        break;
        case 8:
            System.out.println("Pending....");
        
}
         break;
     case 5:
        System.out.println("*** TONES 🎶 ***");
        System.out.println("1. Ringing tone");
        System.out.println("2. Ringing volume");
        System.out.println("3. Incoming call alert");
        System.out.println("4. Composer");
        System.out.println("5. Message alert tone");
        System.out.println("6. Keypad tones");
        System.out.println("7. Warning and game tones");
        System.out.println("8. Vibration alert");
        System.out.println("9. Screen saver");
    System.out.println("Enter a number to select an option:");
    int tones = input.nextInt();
        switch (tones){
        case 1: 
            System.out.println("Pending....");
            break;
        case 2:
            System.out.println("Pending....");
            break;
        case 3:
            System.out.println("Pending....");
            break;
        case 4:
            System.out.println("Pending....");
            break;
        case 5:
            System.out.println("Pending....");
            break;
        case 6:
            System.out.println("Pending....");
            break;
        case 7:
            System.out.println("Pending....");
            break;
        case 8:
            System.out.println("Pending....");
            break;
        case 9:
            System.out.println("Pending....");
        default:
            System.out.print("Invalid option");
}
    break;
    case 6:
        System.out.println("*** SETTINGS ⚙️ ***");
        System.out.println("1. Call settings");
        System.out.println("2. Phone settings");
        System.out.println("3. Security settings");
        System.out.println("4. Restore factory settings");
    int settings = input.nextInt();
        switch (settings){
        case 1:
            System.out.println("1. Automatic rediall");
            System.out.println("2. Speed dialling ");
            System.out.println("3. Call waiting options");
            System.out.println("4. Own number sending");
            System.out.println("5. Phone line in use");
            System.out.println("6. Automatic answer");
    System.out.println("Enter a number to select an option:");
    int callSettings = input.nextInt();
            switch (callSettings){
            case 1: 
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            case 3:
            System.out.println("Pending....");
            break;
            case 4:
            System.out.println("Pending....");
            break;
            case 5:
            System.out.println("Pending....");
            break;            
            case 6:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
}
        break;
        case 2:
            System.out.println("1. Language");
            System.out.println("2. Cell info display");
            System.out.println("3. Welcome note");
            System.out.println("4. Network selection");
            System.out.println("5. Lights");
            System.out.println("6. Confirm SIM service actions");
    System.out.println("Enter a number to select an option:");
    int phoneSettings = input.nextInt();
            switch (phoneSettings){
            case 1: 
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            case 3:
            System.out.println("Pending....");
            case 4:
            System.out.println("Pending....");
            break;
            case 5:
            System.out.println("Pending....");
            break;            
            case 6:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
}            
        break;
        case 3:
            System.out.println("1. Pin code request");
            System.out.println("2. Call barring service");
            System.out.println("3. Fixed dialling");
            System.out.println("4. Closed user group");
            System.out.println("5. Phone security");
            System.out.println("6. Change access codes");
    System.out.println("Enter a number to select an option:");
    int securitySettings = input.nextInt();
            switch (securitySettings){
            case 1: 
            System.out.println("Pending....");
            break;
            case 2:
            System.out.println("Pending....");
            break;
            case 3:
            System.out.println("Pending....");
            case 4:
            System.out.println("Pending....");
            break;
            case 5:
            System.out.println("Pending....");
            break;            
            case 6:
            System.out.println("Pending....");
            break;
            default:
            System.out.println("Invalid option");
}                              
        break;
        case 4:
            System.out.println("Pending....");
}
    break;
    case 7:
    System.out.println("No option available");
    break;

    case 8:
    System.out.println("No option available");
    break;

    case 9:
    System.out.println("No option available");
    break;
    case 10:
    System.out.println("No option available");

   
    break;
     case 11:
        System.out.println("*** CLOCK 🕕 ***");
        System.out.println("1. Alarm clock");
        System.out.println("2. Clock settings");
        System.out.println("3. Date setting");
        System.out.println("4. Stopwatch");
        System.out.println("5. Countdown timer");
        System.out.println("6. Auto update of date and time");
    System.out.println("Enter a number to select an option:");
    int clock = input.nextInt();
        switch (clock){
        case 1: 
            System.out.println("Pending....");
            break;
        case 2:
            System.out.println("Pending....");
            break;
        case 3:
            System.out.println("Pending....");
            break;
        case 4:
            System.out.println("Pending....");
            break;
        case 5:
            System.out.println("Pending....");
            break;
        case 6:
            System.out.println("Pending....");
            break;
        default:
            System.out.print("Invalid option");

}
         break;
    case 12:
    System.out.println("No option available");
    break;

    case 13:
    System.out.println("No option available");
    break;
}
}
}
