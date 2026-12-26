# Keçi Kafa (Minecraft 26.3, Fabric)

## .jar dosyasını alma (GitHub, bilgisayara kurulum gerektirmez)
1. github.com'da yeni bir depo (repository) aç.
2. Bu zip'i çıkar, `kecikafa` klasörünün İÇİNDEKİ her şeyi depoya yükle (Add file > Upload files).
3. `.github/workflows/build.yml` yüklenmediyse: Add file > Create new file, ad olarak bu yolu yaz, içeriği yapıştır.
4. Actions sekmesi > "Modu derle" > biten çalışmayı aç > Artifacts > `kecikafa-jar`.

## Kendi bilgisayarında
JDK 25 ve Gradle 9.6.0 kur, bu klasörde `gradle build` çalıştır. Çıktı: `build/libs/kecikafa-1.0.0.jar`

## Oyuna kurulum
Fabric Loader 0.19.5+ ve 26.3 için Fabric API gerekir. İki jar'ı `mods` klasörüne koy.
Test: `/time set night` veya `/summon kecikafa:goat_stalker`
