# iNaviMaps SDK for Android Demo
Android 플랫폼에서 아이나비 지도를 사용하기 위한 프로젝트 기본 설정 방법을 설명합니다.  
- `0.20.0 미만 버전은 일정 시간이 지난 후 지원이 종료될 수 있습니다. 0.20.0 이상 버전으로 업그레이드를 권장합니다.`
- 0.20.0 미만 버전의 설명은 [이전 README.md](./README_DEPRECATED.md)를 참조하시기 바랍니다.

## 사전 준비
- 아이나비 지도를 사용하기 위해서는 인증을 위한 **APP KEY**가 필요합니다.

### 서비스 활성화 및 APP KEY 발급
- **APP KEY** 발급을 위해서는 **[iMPS](https://mapsapi.inavisys.com/)** 계정이 필요합니다. 계정이 없다면 먼저 계정을 생성해주세요.
- **[iMPS Console](https://mapsapi.inavisys.com/dash-board/)** 에서 APP을 생성합니다.
- 생성된 APP에서 상품을 신청을 신청하시면, **APP KEY**를 확인할 수 있습니다.

## Project 환경 구성
다음과 같이 Project 및 App 모듈 레벨의 build.gradle 파일에 아이나비 지도 저장소를 추가하고, 의존성을 설정합니다.

```gradle
/* Root Project build.gradle */
allprojects {
    repositories {
        google()
        ...
        // 아이나비 지도 저장소
        maven {
            url 'https://repo.inavi.com/artifactory/maps'
        }
    }
}
```

```gradle
/* App Module build.gradle */
dependencies {
    implementation 'com.inavi.mapsdk:inavi-maps-sdk:0.21.0'
}
```

## APP KEY 설정
발급받은 APP KEY를 설정할 수 있도록 아래의 두 가지 방법을 제공합니다.
> `APP KEY가 설정되지 않으면 지도 초기화 단계에서 인증 오류가 발생합니다.`

### 1. AndroidManifest.xml에서 설정
`AndroidManifest.xml`에 다음과 같이 `<meta-data>`를 추가하여 APP KEY를 설정할 수 있습니다.
```xml
<!-- AndroidManifext.xml -->
<manifest>
    <application>
        <meta-data
            android:name="com.inavi.mapsdk.AppKey"
            android:value="YOUR_APP_KEY" />
    </application>
</manifest>
```

### 2. InaviMapSdk API 호출로 설정
Application 생성 시점에 동적으로 [InaviMapSdk](https://inavi-systems.github.io/inavi-maps-sdk-reference/android/com/inavi/mapsdk/maps/InaviMapSdk.html) 싱글턴 객체의 함수를 호출하여 APP KEY를 설정할 수 있습니다.

```kotlin  
// Kotlin  
InaviMapSdk.getInstance(context).appKey = "YOUR_APP_KEY"  
```  

## 난독화(Obfuscation) 설정
R8/ProGuard를 사용하는 릴리스 빌드에서는 iNavi Maps SDK 관련 클래스 보존을 위해 아래 규칙을 proguard-rules.pro 또는 consumer-rules.pro에 필수로 추가해야 합니다.

```pro
-keep class com.inavi.mapsdk.** { *; }
-dontwarn com.inavi.mapsdk.**
```

## 주요 iNavi Maps SDK 안내
추가적인 iNavi Maps SDK 사용법은 [iMPS](https://mapsapi.inavisys.com/)를 참고하시기 바랍니다.
- [사업 제휴 문의](mailto:hongspan@inavi.kr)
- [기술 문의](mailto:abskl@inavi.kr)


## License
© 2019-2025. iNavi Systems Corp. All rights reserved.

Licensed under the Apache License, Version 2.0 (the "License");  
you may not use this file except in compliance with the License.  
You may obtain a copy of the License at

http://www.apache.org/licenses/LICENSE-2.0  
Unless required by applicable law or agreed to in writing, software  
distributed under the License is distributed on an "AS IS" BASIS,  
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.  
See the License for the specific language governing permissions and  
limitations under the License.