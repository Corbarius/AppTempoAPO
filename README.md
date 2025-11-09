# App Tempo APO

Um aplicativo Android para consulta de previsão do tempo, desenvolvido como parte do projeto da disciplina de Programação de Dispositivos Móveis do curso de Análise e Desenvolvimento de Sistemas da UNIPAR EAD.

## Sobre o Autor

*   **Nome:** Fabio Corbari
*   **RA:** 9048952
*   **Curso:** Análise e Desenvolvimento de Sistemas - Unipar EAD

## Funcionalidades

*   **Previsão do Tempo:** Exibe a previsão do tempo para os próximos dias em uma lista de cartões, consumindo a API da HG Brasil.
*   **Visualização em Mapa:** Mostra um marcador no mapa correspondente à cidade cuja previsão está sendo exibida.
*   **Seleção de Cidade por QR Code:** Permite que o usuário troque a cidade da consulta de forma rápida, escaneando um QR Code que contenha o nome da cidade.
*   **Interface Moderna:** Utiliza componentes do Material Design para uma experiência de usuário limpa, fluida e com animações.
*   **Arquitetura Moderna:** Desenvolvido com arquitetura MVVM (Model-View-ViewModel), utilizando `ViewModel` e `LiveData` para um gerenciamento de estado robusto e desacoplado.

## Configuração do Projeto

Para compilar e executar o projeto, é necessário configurar as chaves de API para os serviços de previsão do tempo e mapas.

### 1. Chave da API - HG Brasil Weather

1.  Obtenha sua chave de API no site [console.hgbrasil.com](https://console.hgbrasil.com/).
2.  Abra o arquivo `app/build.gradle.kts` no Android Studio.
3.  Encontre a linha:
    ```kotlin
    buildConfigField("String", "HG_BRASIL_API_KEY", "\"SUA_CHAVE_API_AQUI\"")
    ```
4.  Substitua `SUA_CHAVE_API_AQUI` pela sua chave real.

### 2. Chave da API - Google Maps

1.  Obtenha sua chave de API no [Google Cloud Console](https://console.cloud.google.com/), garantindo que a API do Maps SDK for Android esteja ativada.
2.  Abra o arquivo `app/src/main/AndroidManifest.xml`.
3.  Encontre a tag `<meta-data>` com o nome `com.google.android.geo.API_KEY`.
    ```xml
    <meta-data
        android:name="com.google.android.geo.API_KEY"
        android:value="SUA_CHAVE_API_MAPS_AQUI" />
    ```
4.  Substitua `SUA_CHAVE_API_MAPS_AQUI` pela sua chave real.

Após configurar as chaves, sincronize o projeto com o Gradle e execute o aplicativo.
