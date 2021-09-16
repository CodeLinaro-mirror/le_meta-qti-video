inherit cmake sdllvm

SUMMARY = "Codec2 multimedia framework"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

DEPENDS += "llvm-arm-toolchain-native \
        libcutils \
        libion \
        gbm \
        libutils \
        linux-msm-headers \
        system-core-headers"

SRCREV = "${AUTOREV}"
FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/le-codec2-port/codec2/"

S = "${WORKDIR}/vendor/qcom/opensource/le-codec2-port/codec2"

PACKAGE_ARCH = "${MACHINE_ARCH}"

SOLIBS = ".so"
FILES_SOLIBSDEV = ""

CXXFLAGS += "-I${STAGING_INCDIR} \
             -I${STAGING_KERNEL_BUILDDIR}/usr/include/ \
             -I${STAGING_INCDIR}/ion_headers \
             -I${STAGING_INCDIR}/drm \
             -I${STAGING_INCDIR}/c++/ \
             -I${STAGING_INCDIR}/c++/${TARGET_SYS} "

TOOLCHAIN = "sdllvm"
