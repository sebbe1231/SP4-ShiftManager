UC1 - StartProgram
Main: Program Starts
Sunny day: The system displays 2 options. If the user wants to proceed as an employee which then leads the user to UserLogin (UC6) or if the user wants to proceed as a company which then displays CreateCompany(UC2) or CompanyLogin(UC3).

UC2 - CreateCompany
Main: Create a company
Sunny day: The system prompts for a company name and password, then creates the company and displays UC8 - ShowCompanyMenu.

Rainy day: A company name is taken or a field is empty. The system shows a message and prompts again.

UC3 - CompanyLogin
Main: Company logs in
Sunny day: The company can login and is directed to their homepage
Rainy day: The Company name/ID or password is wrong, and they will be asked to do it again.

UC4 - CreateUser
Main: User account is created by company
Sunny day: An account is successfully created for the user, and the company decides if it is a manager or employee, giving them different permissions.
Rainy day: The email/phone number already exists, and they are asked to try again.

UC5 - DeleteUser
Main: Delete a user
Sunny day: The user is successfully deleted and removed from the database. Only available from a company account
Rainy day: The user cannot be found in the database, and the company is asked to try again

UC6 - UserLogin
Main: User login in to account
Sunny day: User successfully logs in, using either phone number or email
Rainy day: Password or phonenumber/email is wrong, user is asked to try again



UC7 - ShowUserMenu
Main: See an overview of your account, and others if you choose to, and your own account information, including your upcoming shifts
Sunny day: All the information is shown correctly
Rainy day: No user logged in somehow or missing data from database

UC8 - ShowCompanyMenu
Main: Shown after successful company login/creation. The menu is reserved for the company. It is possible to create/delete employee accounts (CreateUser UC4 and DeleteUser UC5)

Rainy day:


UC9 - MyShifts
Main: Display a timesheet of all individual shifts that's assigned to the userID with color green, spanning from the selected week.
Sunny day: The user can clearly see his own shift on the timesheet with color coordination.
Rainy day: The user doesn't have any shift, so the user isn’t shown on the timesheet.

UC10 - CancelRequest
Main: Cancel a request the user has made for a shift
Rainy day: The hsift was already approved



UC11 - RequestSickDay
Main: Employee requests a sick day with given shift
Sunny day: Request goes through and the sick day is registered
Rainy day: Request does not go through or shift is not found

UC12 - RequestShift
Main: Request an available shift from the timesheet in UC7. The user is asked to confirm. Necessary info is shown, such as shift duration and pay.

Rainy day: ((The necessary info could not be calculated (?))


UC13 - AssignShift
Main: Only accessible by ManagerID assigned by CompanyID, which has access to assign employees to shifts on the timesheet.
Sunny day: Assignment goes through, UserID matches and shift is registered.
Rainy day: There are no available spaces on the timesheet to assign new shifts.


UC14 - EditShift
Main: Edit a users shift, only available for managers
Sunny day: The manager successfully edits a users shift and it is saved in the database and updated for the employee
Rainy day: User is not a manager, or employee whose shift is to be edited, is not found, or shift not found

UC15 - AddWorkstation
Main: Allows a manager to add a workstation in a timesheet. For example, a restaurant has a meat workstation, a vegetable workstation, a cleaning workstation, and others. The manager can add/remove workstations and coordinate employees' workstations for the day.

UC16 - AcceptShiftRequest
Main: A manager can accept a sick day/shift swap from employees
Sunny day: The request is accepted and the shifts are edited as per the request
Rainy day: The shifts can not be found or can not be edited as per the request

UC17 - LogOut
Main: The user can log out. All user data is removed from the program running locally, and is clear for someone else to log in

Rainy day: the user is still connected to the database
