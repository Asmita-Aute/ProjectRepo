#EVENT PROCESSING SYSTEM
#PREPARED BY: Miss.Asmita.N.Aute

# Add an Event
def add_event(event):
	event=input("Enter the event:")
	event_queue.append(event)
	print("Event added:", event)


# Display Pending Events
def display_pending_events():
    if len(event_queue) == 0:
        print("No pending events.")
    else:
        print("Pending Events:")
        for event in event_queue:
            print(event)


# Process the Next Event
def process_next_event():
    if len(event_queue) == 0:
        print("No events to process.")
    else:
        event = event_queue.pop(0)
        print("Processing:", event)
        

# Cancel an Event
def cancel_event(event):
	event=input("Enter event to br cancelled:")
	if event in event_queue:
		event_queue.remove(event)
		print("Event canceled:", event)
	else:
		print("Event not found:", event)

# Main program
event_queue=[]
print("WELCOME TO EVENT MANAGEMENT SYSTEM ")
print("Prepared By: Miss.Asmita.N.Aute")

#Menu Driven
while(True):
	print("***MENU***")
	print("1.ADD AN EVENT")
	print("2.Process the Next Event")
	print("3.Display Pending Events")
	print("4.Cancel an Event")
	print("5.EXIT")
	
	choice=int(input("ENTER YOUR CHOICE:"))
	if choice==1:
		add_event(event_queue)
		
	elif choice==2:
		process_next_event()
		
	elif choice==3:
		display_pending_events()
		
	elif choice==4:
		cancel_event(event_queue)
		
	elif choice==5:
		print("THANK YOU")
		break
		
	else:
		print("INVALID CHOICE")