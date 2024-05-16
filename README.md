## V0 (Not delivered) Sodent Validator
Generate an Excel with all products from Sodent website.


## V1 (Delivered from master branch) Offer generator
PdfGenerator with offers complete and delivered (master branch)

## V2 (Delivered from catalog_generator branch) Catalog generator
PdfGenerator with multiple configurations in order to deliver a catalog. 
- One configuration means one layout of products
- This version is containing 5 layout versions
- It must be configurable (the user can set how many pages per configuration will be generated)

Final product will contain multiple pdf files merged into a single pdf file.

Build with maven 3.9.2 and Java 11 (temurin)

### Informations:
- In PDFBox, the x and y coordinates are relative to the lower-left corner of the page, with the x-axis increasing towards the right and the y-axis increasing towards the top.
  - Transform the coordinates 0,0 for top, left corner -> contentStream.transform(new Matrix(1, 0, 0, -1, 0, page.getMediaBox().getHeight()));
- Each PDPageContentStream object is associated with a single page, and it writes its content to the page's content stream.

TODO: Implement ContentGenerators based on configurations. (DONE)

Deliverable must have two folders in the same folder where the jar file is located:
- images (where all images will be downloaded)
- base_images (where the base of the application images are located: brands, logo, etc)
- brand_images (folder with all brands, where the branch images are searched for all products)
- cover_images (like the name says)
- producatori (images with brands from the brands pages)
- AdventPro-Bold.ttf and AdventPro-Medium.ttf
- start.bat Application start-up