@echo off
title CLIENT - Vignette Socket
cd /d C:\Users\pc\eclipse-workspace\VIgnette_Socket
powershell -NoProfile -Command "Add-Type -Name W -Namespace C -MemberDefinition '[DllImport(\"kernel32.dll\")]public static extern bool SetConsoleMode(IntPtr h,uint m);[DllImport(\"kernel32.dll\")]public static extern IntPtr GetStdHandle(int n);' ; [C.W]::SetConsoleMode([C.W]::GetStdHandle(-11),7) | Out-Null"
(echo 12345AB&echo essence&echo 9&echo Oui&echo AB999CD&echo hybride&echo 12&echo Non) | java -cp bin client.Client
