#if canImport(Testing)
import Testing
import AccelerateSrc

@Suite("AccelerateSrc Swift Export Tests")
struct AccelerateSrcExportTests {
    @Test("AccelerateSrc exports framework configuration")
    func testFrameworkConfiguration() throws {
        #expect(AccelerateSrc.shared.FRAMEWORK_NAME == "Accelerate")
    }
}
#elseif canImport(XCTest)
import XCTest
import AccelerateSrc

final class AccelerateSrcExportTests: XCTestCase {
    func testFrameworkConfiguration() throws {
        XCTAssertEqual(AccelerateSrc.shared.FRAMEWORK_NAME, "Accelerate")
    }
}
#endif
