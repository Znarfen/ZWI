
localStorage.setItem('currentPath', '/root');

/** get curent file path */
function getCurrentPath() {return localStorage.getItem('currentPath');}

/** set a new path */
function setCurrentPath(path) {
    localStorage.setItem('currentPath', path);
    updateFilePath();
}

/** get curent file path */
function createFile(name, type) {

    const file = document.createElement('div');
    const img = document.createElement('img');

    img.setAttribute('alt', "n/a");

    if (!type) {
        file.addEventListener('click', () => folderClicked(name));
        type = "";
        img.setAttribute('src', "src/icons/folder.png");
        
    }
    else {
        file.addEventListener('click', () => fileClicked(`${getCurrentPath()}/${name}`, type)); 

        let presivedType = type;

        switch (type) {
            case "png":
                presivedType = "img"
                break;
            case "jpeg":
                presivedType = "img"
                break;
            case "jpg":
                presivedType = "img"
                break;
            case "svg":
                presivedType = "img"
                break;
        }

        src = `src/icons/${presivedType}.png`

        img.setAttribute('src', src);
    
        img.onerror= () => img.setAttribute('src', "src/icons/file.png");

        type = `.${type}`;
    }

    file.className = "file-element";
    file.id = type;
    
    file.appendChild(img); 
    file.appendChild(Object.assign(document.createElement('p'), { textContent: `${name}${type}` }));
    
    document.querySelector('.file-system').appendChild(file);
}

//** update the file path on the page and in localstorage */
function updateFilePath() {
    updateFileSystem();
    const path = document.querySelector('.file-path');

    while (path.firstChild !== null) path.removeChild(path.firstChild);

    localStorage.getItem('currentPath').split('/').forEach((folder, i) => {

        const file = document.createElement('p');
        file.id = i;
        file.className = 'file-path-element'
        
        file.addEventListener('click', () => {
            let newPath = '';
            const folders = document.querySelector('.file-path').getElementsByClassName('file-path-element');
            for (let j = 0; j < folders.length; j++) {
                const otherFolder = folders[j];
                newPath += otherFolder.innerHTML
                if (otherFolder.id == file.id) {
                    newPath;
                    setCurrentPath(newPath);
                    break;
                }
            }
        });

        file.innerHTML = `/${folder}`;
        
        if (i != 0) path.appendChild(file);

    });
}

function folderClicked(name) {
    localStorage.setItem('currentPath', `${localStorage.getItem('currentPath')}/${name}`);
    updateFilePath();
}

function fileClicked(path, type) {
    console.log(`${path}`);
}

function updateFileSystem() {
    const fileSys = document.querySelector(".file-system");

    if (fileSys) fileSys.replaceChildren();

    // get files.
    getFiles(getCurrentPath()).then(data => {
        Object.values(data).forEach(file => {
            createFile(file.name.split(".")[0], file.name.split(".")[1])
        });
    });

    /** 
    //dummy files
    createFile('NewFolder');
    createFile('server', 'js');
    createFile('serverV2', 'ts');
    createFile('main', 'java');
    createFile('text', 'txt');
    createFile('img1', 'png');
    createFile('img2', 'jpeg');
    createFile('img3', 'jpg');
    createFile('img4', 'svg');

    createFile('unkown', 'c');
    */
}

updateFilePath();


