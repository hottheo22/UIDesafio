# FirebaseUI Desafio - Android Kotlin

Este projeto implementa:

- Cadastro de novos usuários por e-mail e senha.
- Login com usuários existentes.
- Redefinição de senha por e-mail.
- Outro método de login: Google.
- Interface padrão FirebaseUI Auth.

## Como abrir

1. Extraia o ZIP.
2. Abra a pasta `FirebaseUIDesafio` no Android Studio.
3. No Firebase Console, crie um app Android com o pacote:

```text
com.example.firebaseuidesafio
```

4. Baixe o arquivo `google-services.json` e coloque dentro da pasta:

```text
app/google-services.json
```

5. No Firebase Console, vá em Authentication > Sign-in method e ative:

- Email/Password
- Google

6. Para login com Google funcionar, cadastre a SHA-1 do projeto no Firebase.

No terminal do Android Studio, use:

```bash
./gradlew signingReport
```

No Windows, use:

```bash
gradlew signingReport
```

Copie a SHA-1 da variante debug e cole nas configurações do app Android no Firebase.

7. Sincronize o Gradle e execute o app.

## Observação

O projeto não inclui `google-services.json`, porque esse arquivo é gerado na sua conta Firebase e contém os dados do seu app.
