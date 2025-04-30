SUMMARY = "QTI Video opensource package groups"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

LICENSE = "BSD-3-Clause"

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    packagegroup-qti-video \
'

RDEPENDS:packagegroup-qti-video += " \
    ${@bb.utils.contains('COMBINED_FEATURES', 'qti-video', 'video-kernel', '', d)} \
"
