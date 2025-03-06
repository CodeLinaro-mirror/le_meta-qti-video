SUMMARY = "Codec2 multimedia framework"
DESCRIPTION = "Codec2 is a codec framework introduced by Google. This is to eventually replace OpenMax-IL."
HOMEPAGE = "https://www.codeaurora.org/"
SECTION = "multimedia"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=89aea4e17d99a7cacdbeed46a0096b10"

DEBUG_PREFIX_MAP:remove = "-fcanon-prefix-map"
DEPENDS += "gbm \
            libcutils \
	    libdmabufheap \
            libion \
            liblog \
            linux-msm-headers \
            libutils \
            media-headers \
            system-core-headers"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/codec2"

SRC_DIR = "${WORKSPACE}/vendor/qcom/opensource/codec2"

S = "${WORKDIR}/vendor/qcom/opensource/codec2"

SOLIBS = ".so"
FILES_SOLIBSDEV = ""

inherit cmake
EXTRA_OECMAKE += " -DCMAKE_INCLUDE_PATH:PATH=${STAGING_INCDIR}/linux-msm/usr/include"
do_configure[depends] += "virtual/kernel:do_shared_workdir"

PACKAGE_ARCH = "${MACHINE_ARCH}"


CXXFLAGS += "-I${STAGING_INCDIR} \
             -I${STAGING_KERNEL_BUILDDIR}/include \
             -I${STAGING_KERNEL_BUILDDIR}/usr/include \
             -I${STAGING_INCDIR}/drm \
             -I${STAGING_INCDIR}/ion_headers \
             -I${STAGING_INCDIR}/kernel-headers \
             -I${STAGING_INCDIR}/c++/ \
             -I${STAGING_INCDIR}/c++/${TARGET_SYS}"

TOOLCHAIN = "sdllvm"
