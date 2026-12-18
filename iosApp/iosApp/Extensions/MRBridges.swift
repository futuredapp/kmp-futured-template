// swiftlint:disable:this file_name - reason: the moko-resources bridge extends several MR resource types, so no single type names the file
import KMP
import SwiftUI

// reason: capitalized so call sites read as a resource namespace, `Localizable.key.localized`
// swiftlint:disable:next identifier_name
let Localizable = MR.strings()

extension KMP.StringResource {
    /**
     Localizes shared KMP String resource when accessed directly by `Localizable` object.
     */
    var localized: String {
        desc().localized()
    }
}

extension KMP.ColorResource {
    /**
     Converts KMP Color resource to SwiftUI Color.
     */
    var color: SwiftUI.Color {
        Color(uiColor: getUIColor())
    }
}

extension KMP.ImageResource {
    /**
     Converts KMP Image resource to SwiftUI Image.
     */
    var image: Image {
        let uiImage = toUIImage()
        assert(uiImage != nil, "ImageResource cannot be converted to UIImage")
        return Image(uiImage: uiImage ?? .init())
    }
}
