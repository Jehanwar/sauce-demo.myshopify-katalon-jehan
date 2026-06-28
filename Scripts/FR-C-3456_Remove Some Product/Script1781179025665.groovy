import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
// ============================================================================
// 1. SETUP: MASUKKAN 3 PRODUK BERBEDA (FR-C-02)
// ============================================================================
WebUI.openBrowser('https://sauce-demo.myshopify.com/')
WebUI.maximizeWindow()
WebUI.delay(10)
// Tambah Produk 1: Grey Jacket
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Catalog/img_GreyJacket'), 10)
WebUI.click(findTestObject('Object Repository/Page_Catalog/img_GreyJacket'))
WebUI.click(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'))
WebUI.delay(1.5)

// Tambah Produk 2: Noir Jacket
WebUI.navigateToUrl('https://sauce-demo.myshopify.com/')
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Catalog/img_NoirJacket'), 10)
WebUI.click(findTestObject('Object Repository/Page_Catalog/img_NoirJacket'))
WebUI.click(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'))
WebUI.delay(1.5)

// Tambah Produk 3: Striped Top
WebUI.navigateToUrl('https://sauce-demo.myshopify.com/')
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Catalog/img_StripedTop'), 10)
WebUI.click(findTestObject('Object Repository/Page_Catalog/img_StripedTop'))
WebUI.click(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'))
WebUI.delay(5)

// ============================================================================
// 2. HAPUS PRODUK PERTAMA VIA DRAWER (FR-C-03)
// ============================================================================
WebUI.navigateToUrl('https://sauce-demo.myshopify.com/collections/all')
WebUI.waitForElementClickable(findTestObject('Object Repository/Component_Cart/lnk_Cart'), 10)
WebUI.click(findTestObject('Object Repository/Component_Cart/lnk_Cart'))

// Panggil tombol "Remove" di laci milik Grey Jacket
WebUI.click(findTestObject('Object Repository/Component_Cart/btn_Remove_GreyJacket_Drawer'))
WebUI.delay(2)

// ============================================================================
// 3. MASUK KE HALAMAN UTAMA /CART (FR-C-05)
// ============================================================================
WebUI.click(findTestObject('Object Repository/Component_Cart/btn_CheckoutDrawer'))
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), 'https://sauce-demo.myshopify.com/cart', false)

// ============================================================================
// 4. HAPUS PRODUK KEDUA DI HALAMAN CART (FR-C-04)
// ============================================================================
// Pakai objek baru yang menembak huruf 'x' milik Noir Jacket
WebUI.click(findTestObject('Object Repository/Component_Cart/btn_Remove_NoirJacket_Page'))
WebUI.delay(2)

// ============================================================================
// 5. HAPUS PRODUK TERAKHIR SAMPAI KOSONG (FR-C-04 & FR-C-06)
// ============================================================================
// Pakai objek baru yang menembak huruf 'x' milik Striped Top
WebUI.click(findTestObject('Object Repository/Component_Cart/btn_Remove_StripedTop_Page'))
WebUI.delay(2)

// Selesai, tutup browser
WebUI.closeBrowser()