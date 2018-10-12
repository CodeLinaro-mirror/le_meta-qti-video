# VIDEO Packages

# Following packages support  32-bit 64-bit compilation.

IMAGE_INSTALL += "media"
IMAGE_INSTALL += "${@bb.utils.contains('MULTILIB_VARIANTS', 'lib32', 'lib32-media', 'media', d)}"
