# VIDEO Packages
IMAGE_INSTALL += "${@base_contains('MULTILIB_VARIANTS', 'lib32', 'lib32-media', 'media', d)}"
