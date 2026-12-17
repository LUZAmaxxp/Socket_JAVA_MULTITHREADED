@echo off
title SERVER - Vignette Socket
cd /d C:\Users\pc\eclipse-workspace\VIgnette_Socket
powershell -NoProfile -Command "Add-Type -Name W -Namespace C -MemberDefinition '[DllImport(\"kernel32.dll\")]public static extern bool SetConsoleMode(IntPtr h,uint m);[DllImport(\"kernel32.dll\")]public static extern IntPtr GetStdHandle(int n);' ; [C.W]::SetConsoleMode([C.W]::GetStdHandle(-11),7) | Out-Null"
java -cp bin seveur.Serveur
