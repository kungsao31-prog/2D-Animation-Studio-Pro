# 2D Animation Studio Pro

Android starter project for a Khmer-first AI Chinese 2D animation studio.

## មានរួចក្នុងកំណែគំរូ
- ផ្ទាំង Android រចនាសម្រាប់ទូរស័ព្ទ
- ប្រអប់សរសេរគំនិតសាច់រឿងជាភាសាខ្មែរ
- ជម្រើសវីដេអូ 9:16 និង 16:9
- ប្លង់ដំណើរការ៖ សាច់រឿង → តួអង្គ → ឈុតឆាក → ចលនា/សំឡេង → MP4

## ចំណាំសំខាន់
នេះជាគម្រោងចាប់ផ្ដើម (UI starter) មិនទាន់ជាកម្មវិធី AI បង្កើតវីដេអូពេញលេញទេ។ ដើម្បីបង្កើតរូបភាព ចលនា និងសំឡេងពិត ត្រូវភ្ជាប់ Backend និងអ្នកផ្តល់សេវា AI។ កុំដាក់ API key នៅក្នុង APK; ត្រូវរក្សាទុកនៅ Backend។

## Build APK តាម GitHub Actions
បង្កើត repository ថ្មី ហើយ upload មាតិកាទាំងអស់ក្នុង ZIP នេះទៅ branch `main`។ GitHub Actions នឹង build `app-debug.apk` ហើយរក្សាទុកជា Artifact នៅពេល workflow ជោគជ័យ។

Package: `com.khmer.animationstudio`
