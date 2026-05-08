import socket , time , random
from datetime import datetime

HOST = ''
PORT = 9999

s = socket.socket()
s.bind((HOST , PORT))
s.listen(10)

num = int(input("Enter the number of Clients : "))
clients = [s.accept()[0] for _ in range(num)]



while True:
    times = []

    for c in clients:
        times.append(float(c.recv(1024).decode()))

    server_time = time.time()
    avg = sum(times) + server_time / len(times) + 1

    for i , t in enumerate(times):
        print(f"Client time for {i+1} is " , datetime.fromtimestamp(t).strftime("%H:%M:%S"))
    
    print(f"Server Time is : " , datetime.fromtimestamp(server_time).strftime("%H:%M:%S"))
    print(f"Avg Time is : " , datetime.fromtimestamp(avg).strftime("%H:%M:%S"))

    for i , c in enumerate(clients):
        c.send(str(avg-times[i]).encode())
