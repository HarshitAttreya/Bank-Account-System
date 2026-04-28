#!/bin/bash
echo "Compiling Java Bank System..."
mkdir -p out
javac -d out src/com/bank/model/Account.java src/com/bank/service/BankService.java src/com/bank/util/ConsoleUI.java src/com/bank/Main.java
echo "Running..."
cd out && java com.bank.Main
