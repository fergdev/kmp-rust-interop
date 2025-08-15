#[cfg(target_os = "android")]
use jni::JNIEnv;
#[cfg(target_os = "android")]
use jni::objects::JClass;
#[cfg(target_os = "android")]
use jni::sys::jstring;

use std::ffi::CString;
use std::os::raw::c_char;

// C-compatible function for both platforms
#[unsafe(no_mangle)]
pub extern "C" fn print_from_rust() -> *const c_char {
    let s = CString::new("Hello from Rust!").unwrap();
    s.into_raw()
}

// JNI wrapper for Android
#[cfg(target_os = "android")]
#[no_mangle]
pub extern "C" fn Java_org_example_project_RustLib_printFromRust(
    env: jni::JNIEnv,
    _class: jni::objects::JClass,
) -> jni::sys::jstring {
    let c_str = print_from_rust();
    let rust_str = unsafe { std::ffi::CStr::from_ptr(c_str) }.to_str().unwrap();
    let output = env.new_string(rust_str).unwrap();
    output.into_raw()
}

