# Service_Appointment_Booking

+ Members:
+ Cabañero, Edrian
+ Nacario, Benedict
+ BSIT(2A)
 
+ Classes: Service, BasicService, DaySchedule, PremiumService, TimeSlot 
+ interface: Schedulable
 
+ Feature:
+ View services and slots: lists every service (code, name, type, duration, total fee) and  every time slot with its status (Open or Taken - customer, service).

+ Book appointment: choose a service code, a slot number, and enter the customer name. Each input is re-asked until valid:
- Service code must exist (case-insensitive).
- Slot must exist and still be open.
- Name must not be blank and must contain letters and spaces only.

+ Cancel appointment: shows the current slots, then frees the chosen slot. Only slots that actually have an appointment can be cancelled; if there are none, the program says so.

+ Appointment summary: after booking, prints the customer, service, time, base fee, add-ons, and total.

+ Input safety: typing letters where a number is expected does not crash the program.