cargo build --release --target aarch64-linux-android
cp target/aarch64-linux-android/release/libr_print.so ../composeApp/src/androidMain/jniLibs/arm64-v8a
